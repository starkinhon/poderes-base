package com.starkinhon.soulsend;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.CombatMode;
import com.starkinhon.poderes.combat.Defense;

import net.minecraft.ChatFormatting;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.game.ClientboundSetCarriedItemPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.item.ItemTossEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.living.LivingSwapItemsEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * As armas de verdade, como item: o escudo do Vanguarda e o machado do Clarão.
 * <p>Cada dono tem uma só, no primeiro lugar da barra. Ela leva um {@link Selo} com um número; o número que vale é o que está em {@link #REGS}. O que
 * tiver outro número (cópia, arma de antes de sair do jogo, de quem trocou de personagem) some quando é visto, e a arma que não está com ninguém volta
 * pro dono. Assim ela nunca some de vez nem fica em dobro, mesmo esquecida num baú.
 * <p>Arma sem selo (menu criativo) é só um item, e ninguém mexe nela.
 */
public final class Arma extends Item {
    /** De quem é, o nome dele e o número dela. */
    public record Selo(UUID dono, String nome, long numero) {
        static final Codec<Selo> CODEC = RecordCodecBuilder.create(i -> i.group(UUIDUtil.CODEC.fieldOf("dono").forGetter(Selo::dono), Codec.STRING.fieldOf("nome").forGetter(Selo::nome), Codec.LONG.fieldOf("numero").forGetter(Selo::numero)).apply(i, Selo::new));
        static final StreamCodec<RegistryFriendlyByteBuf, Selo> REDE = StreamCodec.composite(UUIDUtil.STREAM_CODEC, Selo::dono, ByteBufCodecs.STRING_UTF8, Selo::nome, ByteBufCodecs.VAR_LONG, Selo::numero, Selo::new);
    }

    private static final DeferredRegister.Items ITENS = DeferredRegister.createItems(SoulsEnd.ID);
    private static final DeferredRegister.DataComponents PARTES = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, SoulsEnd.ID);
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Selo>> SELO = PARTES.registerComponentType("arma", b -> b.persistent(Selo.CODEC).networkSynchronized(Selo.REDE));

    /** A lista são os golpes que saem mesmo sem a arma: o C do Vanguarda vira corrida de ombro ({@link #longe}). */
    public static final DeferredItem<Arma> ESCUDO = ITENS.register("escudo", () -> new Arma("vanguarda", Set.of(2), true));
    public static final DeferredItem<Arma> MACHADO = ITENS.register("machado", () -> new Arma("clarao", Set.of(), false));
    private static final List<DeferredItem<Arma>> TODAS = List.of(ESCUDO, MACHADO);

    /** Jogada no chão, espera esse tanto por um aliado antes de voltar. */
    private static final int NO_CHAO = 240;
    /** Com o escudo na mão, a defesa: quanto gasta da barra e quanto do dano que passaria ainda passa. */
    private static final double GASTA = .35, PASSA = .4;

    private final String dono;
    private final Set<Integer> semArma;
    private final boolean presta;
    private Arma(String dono, Set<Integer> semArma, boolean presta) {
        super(new Item.Properties().stacksTo(1).fireResistant());
        this.dono = dono;
        this.semArma = semArma;
        this.presta = presta;
    }

    private static final class Reg {
        final long numero;
        String com = "";
        ItemEntity chao;
        Reg(long numero) { this.numero = numero; }
    }
    private record Chave(UUID dono, Arma qual) {}
    private static final Map<Chave, Reg> REGS = new HashMap<>();
    private static long numeros = System.currentTimeMillis() * 1000;

    static void registra(IEventBus bus, IEventBus jogo) {
        ITENS.register(bus);
        PARTES.register(bus);
        bus.addListener((net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent e) -> { if (e.getTabKey() == net.minecraft.world.item.CreativeModeTabs.COMBAT) TODAS.forEach(e::accept); });
        Defense.shield = e -> comEscudo(e) ? new double[]{GASTA, PASSA} : null;
        jogo.addListener((ItemTossEvent e) -> {
            // a que não se empresta não sai da mão: o item some aqui e volta pro lugar no próximo tick
            if (e.getEntity().getItem().getItem() instanceof Arma a && !a.presta && e.getEntity().getItem().has(SELO)) e.setCanceled(true);
        });
        // F é defender e também trocar de mão. Com o escudo, o primeiro F leva ele pra mão esquerda e ele fica lá (a direita livre pra outra
        // arma); agachado + F traz de volta. O machado grande não troca de mão
        jogo.addListener((LivingSwapItemsEvent.Hands e) -> {
            ItemStack esquerda = e.getItemSwappedToOffHand(), direita = e.getItemSwappedToMainHand();
            boolean volta = direita.getItem() == ESCUDO.get() && !e.getEntity().isShiftKeyDown();
            if (esquerda.has(SELO) && esquerda.getItem() != ESCUDO.get() || direita.has(SELO) && volta) e.setCanceled(true);
        });
        jogo.addListener((EntityJoinLevelEvent e) -> {
            if (e.getLevel().isClientSide() || !(e.getEntity() instanceof ItemEntity i) || !(i.getItem().getItem() instanceof Arma a) || !i.getItem().has(SELO)) return;
            Reg r = vale(i.getItem());
            if (r == null) e.setCanceled(true);
            else r.chao = i;
        });
        jogo.addListener((ItemEntityPickupEvent.Pre e) -> {
            ItemStack s = e.getItemEntity().getItem();
            if (s.getItem() instanceof Arma && s.get(SELO) instanceof Selo q && (vale(s) == null || !podeTer(e.getPlayer(), q))) e.setCanPickup(TriState.FALSE);
        });
        jogo.addListener((LivingDropsEvent e) -> e.getDrops().removeIf(i -> i.getItem().getItem() instanceof Arma && i.getItem().has(SELO)));
    }

    // ---------- de quem é, e com quem está ----------

    private static Arma daPessoa(ServerPlayer p) {
        String q = Personagens.qual(p);
        for (var a : TODAS) if (a.get().dono.equals(q)) return a.get();
        return null;
    }
    /** O registro dessa arma, se ela é a que vale. */
    private static Reg vale(ItemStack s) {
        Selo q = s.get(SELO);
        Reg r = q == null ? null : REGS.get(new Chave(q.dono, (Arma) s.getItem()));
        return r != null && r.numero == q.numero ? r : null;
    }
    private static boolean podeTer(Player p, Selo q) {
        if (p.getUUID().equals(q.dono)) return true;
        ServerPlayer d = p.getServer().getPlayerList().getPlayer(q.dono);
        return d != null && Grupo.juntos(d, p);
    }

    static void tick(MinecraftServer s) {
        if (s.getTickCount() % 4 != 0) return;
        Set<Reg> vistas = new HashSet<>();
        for (ServerPlayer p : s.getPlayerList().getPlayers()) {
            Inventory inv = p.getInventory();
            for (int i = 0; i < inv.getContainerSize(); i++) if (!confere(p, inv.getItem(i), vistas)) inv.setItem(i, ItemStack.EMPTY);
            if (!confere(p, p.containerMenu.getCarried(), vistas)) p.containerMenu.setCarried(ItemStack.EMPTY);
        }
        for (Reg r : REGS.values()) if (r.chao != null) {
            if (!r.chao.isRemoved() && r.chao.getAge() < NO_CHAO && vistas.add(r)) r.com = "";
            else {
                r.chao.discard();
                r.chao = null;
            }
        }
        for (ServerPlayer p : s.getPlayerList().getPlayers()) {
            Arma a = daPessoa(p);
            REGS.keySet().removeIf(k -> k.dono.equals(p.getUUID()) && k.qual != a);
            if (a == null || !p.isAlive() || p.isSpectator()) continue;
            Reg r = REGS.get(new Chave(p.getUUID(), a));
            if (r == null || !vistas.contains(r)) entrega(p, a);
        }
    }
    /** false = esta não pode estar aqui. */
    private static boolean confere(ServerPlayer p, ItemStack s, Set<Reg> vistas) {
        if (!(s.getItem() instanceof Arma) || !(s.get(SELO) instanceof Selo q)) return true;
        Reg r = vale(s);
        if (r == null || !podeTer(p, q) || !vistas.add(r)) return false;
        r.com = p.getUUID().equals(q.dono) ? "" : p.getGameProfile().getName();
        return true;
    }
    /** Põe a arma no primeiro lugar da barra; o que estava lá vai pra um lugar vazio. */
    private static void entrega(ServerPlayer p, Arma a) {
        Reg r = new Reg(++numeros);
        REGS.put(new Chave(p.getUUID(), a), r);
        ItemStack s = new ItemStack(a);
        s.set(SELO, new Selo(p.getUUID(), p.getGameProfile().getName(), r.numero));
        poe(p, s, 0);
    }
    static void poe(ServerPlayer p, ItemStack s, int onde) {
        Inventory inv = p.getInventory();
        ItemStack antes = inv.getItem(onde);
        inv.setItem(onde, s);
        if (antes.isEmpty()) return;
        int livre = inv.getFreeSlot();
        if (livre >= 0) inv.setItem(livre, antes);
        else p.drop(antes, false, true);
    }
    static void saiu(ServerPlayer p) { REGS.keySet().removeIf(k -> k.dono.equals(p.getUUID())); }
    static void limpa() { REGS.clear(); }
    /** Quem morre com a arma de outro perde ela na hora, mesmo guardando o inventário. */
    static void morreu(ServerPlayer p) {
        Inventory inv = p.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) if (inv.getItem(i).getItem() instanceof Arma && inv.getItem(i).get(SELO) instanceof Selo q && !q.dono.equals(p.getUUID())) inv.setItem(i, ItemStack.EMPTY);
    }

    // ---------- na hora do golpe ----------

    /** A tecla de um golpe que usa a arma: põe ela na mão sozinho. true = sem a arma, o golpe não sai. */
    static boolean falta(ServerPlayer p, int tecla) {
        Arma a = daPessoa(p);
        if (a == null) return false;
        // vestido de outro kit (ou sem técnicas) ele não é mais o dono: quem decide é o personagem de agora
        String poder = p.getData(ModAttachments.POWER).power;
        if (!poder.equals(a.dono) && !(tecla >= com.starkinhon.poderes.power.PowerData.SLOT_SHIFT && Mini.sem(poder).equals(a.dono))) return false;
        Reg r = REGS.get(new Chave(p.getUUID(), a));
        Inventory inv = p.getInventory();
        for (int i = 0; r != null && i < inv.getContainerSize(); i++) {
            ItemStack s = inv.getItem(i);
            if (s.getItem() != a || vale(s) != r) continue;
            if (i == Inventory.SLOT_OFFHAND) return false;
            if (!Inventory.isHotbarSlot(i)) {
                inv.setItem(i, inv.getItem(0));
                inv.setItem(0, s);
                i = 0;
            }
            escolhe(p, i);
            return false;
        }
        if (r == null || r.com.isEmpty() && r.chao == null) return false;
        if (a.semArma.contains(tecla) && !p.isShiftKeyDown()) return false;
        if (p.isShiftKeyDown()) {
            REGS.remove(new Chave(p.getUUID(), a));
            if (r.chao != null) r.chao.discard();
            entrega(p, a);
            escolhe(p, 0);
            p.displayClientMessage(Component.empty(), true); // tira o aviso de que ela estava longe
        } else p.displayClientMessage(r.com.isEmpty() ? Component.translatable("soulsend.arma.chao", a.getDescription()) : Component.translatable("soulsend.arma.com", a.getDescription(), r.com), true);
        return true;
    }
    /** A arma dele está com um aliado, ou no chão esperando um. */
    static boolean longe(LivingEntity e) {
        if (!(e instanceof ServerPlayer p) || !(daPessoa(p) instanceof Arma a)) return false;
        Reg r = REGS.get(new Chave(p.getUUID(), a));
        return r != null && (!r.com.isEmpty() || r.chao != null);
    }
    private static void escolhe(ServerPlayer p, int i) {
        if (p.getInventory().selected == i) return;
        p.getInventory().selected = i;
        p.connection.send(new ClientboundSetCarriedItemPacket(i));
    }

    // ---------- emprestar e defender ----------

    /** Agachado, clicar com o direito num aliado entrega a arma na mão dele. */
    @Override public InteractionResult interactLivingEntity(ItemStack pilha, Player quem, LivingEntity alvo, InteractionHand mao) {
        ItemStack s = quem.getItemInHand(mao);
        if (!presta || !quem.isShiftKeyDown() || !(alvo instanceof Player)) return InteractionResult.PASS;
        if (!(quem instanceof ServerPlayer de) || !(alvo instanceof ServerPlayer pra)) return InteractionResult.SUCCESS;
        if (!(s.get(SELO) instanceof Selo q) || vale(s) == null || !podeTer(pra, q)) {
            de.displayClientMessage(Component.translatable("soulsend.arma.so_grupo"), true);
            return InteractionResult.CONSUME;
        }
        Defense.setGuard(de, false);
        quem.setItemInHand(mao, ItemStack.EMPTY);
        poe(pra, s, pra.getInventory().selected);
        de.displayClientMessage(Component.translatable("soulsend.arma.emprestou", getDescription(), pra.getDisplayName()), true);
        pra.displayClientMessage(Component.translatable("soulsend.arma.recebeu", getDescription(), de.getDisplayName()), false);
        return InteractionResult.CONSUME;
    }
    public static boolean comEscudo(LivingEntity e) { return e.getMainHandItem().getItem() == ESCUDO.get() || e.getOffhandItem().getItem() == ESCUDO.get(); }

    /** O botão direito com o escudo é a mesma defesa da tecla de defender. */
    @Override public InteractionResultHolder<ItemStack> use(Level m, Player p, InteractionHand mao) {
        ItemStack s = p.getItemInHand(mao);
        if (this != ESCUDO.get() || !CombatMode.fighter(p)) return InteractionResultHolder.pass(s);
        if (!m.isClientSide) {
            CombatMode.enter(p);
            Defense.setGuard(p, true);
        }
        p.startUsingItem(mao);
        return InteractionResultHolder.consume(s);
    }
    @Override public int getUseDuration(ItemStack s, LivingEntity e) { return 72000; }
    @Override public void onStopUsing(ItemStack s, LivingEntity e, int falta) { if (!e.level().isClientSide && this == ESCUDO.get()) Defense.setGuard(e, false); }

    @Override public void appendHoverText(ItemStack s, TooltipContext c, List<Component> l, TooltipFlag f) {
        if (s.get(SELO) instanceof Selo q) l.add(Component.translatable("soulsend.arma.de", q.nome).withStyle(ChatFormatting.GRAY));
        if (presta) l.add(Component.translatable("soulsend.arma.dica").withStyle(ChatFormatting.DARK_GRAY));
    }
    @Override public boolean shouldCauseReequipAnimation(ItemStack a, ItemStack b, boolean troca) { return troca || a.getItem() != b.getItem(); }
}
