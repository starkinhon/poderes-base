package com.starkinhon.soulsend;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;
import com.starkinhon.poderes.power.Powers;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetCarriedItemPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.living.LivingSwapItemsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * O mini machado. O Clarão chama ele do céu (H), dá pra um aliado (segurando o botão esquerdo nele), puxa de volta (H) ou devolve pro céu
 * (Shift+H). Quem recebe alterna no TAB entre as técnicas dele e as três do mini, que são um poder à parte ("mini_dama").
 * <p>Como nas outras armas, o que vale é o {@link #REGS}: o item é só o que aparece na mão. Cada vez que ele muda de dono ganha outro número, e
 * qualquer item com número velho some quando é visto.
 */
public final class Mini extends Item {
    private static final DeferredRegister.Items ITENS = DeferredRegister.createItems(SoulsEnd.ID);
    public static final DeferredItem<Mini> ITEM = ITENS.register("mini_machado", Mini::new);
    private Mini() { super(new Item.Properties().stacksTo(1).fireResistant()); }

    static final String KIT = "mini_";
    /** O personagem por trás de um poder: "mini_dama" -> "dama". */
    public static String sem(String poder) { return poder.startsWith(KIT) ? poder.substring(KIT.length()) : poder; }
    public static boolean noKit(String poder) { return poder.startsWith(KIT); }

    /** Até onde o H puxa; mais longe que isso (ou em outro mundo), ele some de lá e cai do céu de novo. */
    private static final double PUXA = 40;
    /** Até onde dá pra dar. */
    static final double DA = 24;

    /** com = quem está com ele; null = no ar, até o tick voando. */
    private static final class Reg {
        final long numero;
        UUID com;
        int voando;
        Reg(UUID com) { this.com = com; numero = ++numeros; }
    }
    private static final Map<UUID, Reg> REGS = new HashMap<>();
    private static long numeros = System.currentTimeMillis() * 1000;
    /** O poder que a pessoa vestia antes de trocar pro mini. */
    private static final Map<UUID, String> ANTES = new HashMap<>();
    /** Quem apertou TAB no meio de um golpe, e até que tick isso vale. */
    private static final Map<UUID, Integer> QUERENDO = new HashMap<>();

    static void registra(IEventBus bus, IEventBus jogo) {
        ITENS.register(bus);
        for (String id : Personagens.SEIS) {
            Power p = Powers.get(id);
            Powers.register(new Power(KIT + id, 0x6FC3FF, p.meleeMultiplier(), GolpesMini.tres(), id.equals("vanguarda") ? p.shiftAbilities() : List.of()));
        }
        // no chão ele não existe: jogado, some aqui e volta pra mão no próximo tick
        jogo.addListener((EntityJoinLevelEvent e) -> { if (!e.getLevel().isClientSide() && e.getEntity() instanceof ItemEntity i && eh(i.getItem())) e.setCanceled(true); });
        jogo.addListener((LivingDropsEvent e) -> e.getDrops().removeIf(i -> eh(i.getItem())));
        jogo.addListener((LivingSwapItemsEvent.Hands e) -> { if (eh(e.getItemSwappedToMainHand()) || eh(e.getItemSwappedToOffHand())) e.setCanceled(true); });
    }

    // ---------- com quem está ----------

    private static boolean eh(ItemStack s) { return s.getItem() instanceof Mini && s.has(Arma.SELO); }
    private static ServerPlayer jogador(MinecraftServer s, UUID u) { return u == null ? null : s.getPlayerList().getPlayer(u); }
    /** De quem é o mini que está com essa pessoa; null = não está com nenhum. */
    private static UUID deQuem(Player p) {
        for (var e : REGS.entrySet()) if (p.getUUID().equals(e.getValue().com)) return e.getKey();
        return null;
    }
    /** Está com um mini agora, no servidor e na tela dele. */
    public static boolean comigo(Player p) {
        if (p instanceof ServerPlayer) return deQuem(p) != null;
        Inventory v = p.getInventory();
        for (int i = 0; i < v.getContainerSize(); i++) if (eh(v.getItem(i))) return true;
        return false;
    }
    /** Está com o mini de outra pessoa: só assim dá pra usar as técnicas dele. */
    public static boolean emprestado(Player p) {
        if (p instanceof ServerPlayer) { UUID d = deQuem(p); return d != null && !d.equals(p.getUUID()); }
        Inventory v = p.getInventory();
        for (int i = 0; i < v.getContainerSize(); i++) if (eh(v.getItem(i)) && !v.getItem(i).get(Arma.SELO).dono().equals(p.getUUID())) return true;
        return false;
    }

    static void tick(MinecraftServer s) {
        int agora = s.getTickCount();
        for (UUID u : List.copyOf(QUERENDO.keySet())) {
            ServerPlayer p = jogador(s, u);
            if (p != null && agora <= QUERENDO.get(u) && Estoque.ocupado(p)) continue;
            if (QUERENDO.remove(u) >= agora && p != null) alterna(p);
        }
        if (agora % 4 != 0) return;
        Set<Reg> vistas = new HashSet<>();
        for (ServerPlayer p : s.getPlayerList().getPlayers()) {
            Inventory v = p.getInventory();
            for (int i = 0; i < v.getContainerSize(); i++) if (!vale(p, v.getItem(i), vistas)) v.setItem(i, ItemStack.EMPTY);
            if (!vale(p, p.containerMenu.getCarried(), vistas)) p.containerMenu.setCarried(ItemStack.EMPTY);
        }
        for (UUID u : List.copyOf(REGS.keySet())) {
            Reg r = REGS.get(u);
            ServerPlayer dono = jogador(s, u), com = jogador(s, r.com);
            boolean bom = dono != null && dono.isAlive() && Personagens.qual(dono).equals("clarao") && (r.com == null ? agora <= r.voando : com != null && com.isAlive() && !com.isSpectator() && (com == dono || Grupo.juntos(dono, com) && !Personagens.qual(com).isEmpty()));
            if (!bom) {
                REGS.remove(u);
                for (ServerPlayer p : new ServerPlayer[]{com, com == dono ? null : dono}) if (p != null) avisa(p, "voltou");
            } else if (com != null && !vistas.contains(r)) entrega(u, com);
        }
        for (ServerPlayer p : s.getPlayerList().getPlayers()) if (noKit(p.getData(ModAttachments.POWER).power) && !emprestado(p)) larga(p);
    }
    private static boolean vale(ServerPlayer p, ItemStack s, Set<Reg> vistas) {
        if (!eh(s)) return true;
        Arma.Selo q = s.get(Arma.SELO);
        Reg r = REGS.get(q.dono());
        return r != null && r.numero == q.numero() && p.getUUID().equals(r.com) && vistas.add(r);
    }
    /** Passa a ser dessa pessoa, já na mão: a esquerda do Clarão, a direita de quem recebe. */
    private static void entrega(UUID dono, ServerPlayer p) {
        Reg r = new Reg(p.getUUID());
        REGS.put(dono, r);
        ItemStack s = new ItemStack(ITEM.get());
        ServerPlayer d = jogador(p.server, dono);
        s.set(Arma.SELO, new Arma.Selo(dono, d == null ? "" : d.getGameProfile().getName(), r.numero));
        Inventory v = p.getInventory();
        // o que tinha número velho sai antes, pra não ocupar o lugar
        for (int i = 0; i < v.getContainerSize(); i++) if (eh(v.getItem(i))) v.setItem(i, ItemStack.EMPTY);
        if (p.getUUID().equals(dono)) {
            Arma.poe(p, s, Inventory.SLOT_OFFHAND);
            return;
        }
        escudoNaEsquerda(p);
        Arma.poe(p, s, v.selected);
    }
    private static void voa(UUID dono, MinecraftServer s, double segundos) {
        Reg r = new Reg(null);
        r.voando = s.getTickCount() + (int) Math.ceil(segundos * 20) + 20;
        REGS.put(dono, r);
    }
    /** O Vanguarda segura os dois: o escudo passa pra esquerda e deixa a direita livre. */
    private static void escudoNaEsquerda(ServerPlayer p) {
        Inventory v = p.getInventory();
        for (int i = 0; i < v.getContainerSize(); i++) if (i != Inventory.SLOT_OFFHAND && v.getItem(i).getItem() == Arma.ESCUDO.get() && v.getItem(i).has(Arma.SELO)) {
            ItemStack e = v.getItem(i);
            v.setItem(i, ItemStack.EMPTY);
            Arma.poe(p, e, Inventory.SLOT_OFFHAND);
            return;
        }
    }
    /** Na hora do golpe ele vem pra mão sozinho. */
    private static void naMao(ServerPlayer p) {
        Inventory v = p.getInventory();
        for (int i = 0; i < v.getContainerSize(); i++) if (eh(v.getItem(i))) {
            int pra = i;
            if (!Inventory.isHotbarSlot(i)) {
                ItemStack s = v.getItem(i);
                v.setItem(i, v.getItem(v.selected));
                v.setItem(v.selected, s);
                pra = v.selected;
            }
            if (v.selected != pra) {
                v.selected = pra;
                p.connection.send(new ClientboundSetCarriedItemPacket(pra));
            }
            return;
        }
    }
    static void limpa() {
        REGS.clear();
        ANTES.clear();
        QUERENDO.clear();
    }

    // ---------- as teclas ----------

    static final int CHAMA = 0, DEVOLVE = 1, ENTREGA = 2, TROCA = 3;
    public static void tecla(ServerPlayer p, int o, int quem) {
        switch (o) {
            case CHAMA -> chama(p);
            case DEVOLVE -> devolve(p);
            case ENTREGA -> da(p, quem);
            case TROCA -> alterna(p);
            default -> {}
        }
    }
    private static void avisa(ServerPlayer p, String k, Object... a) { p.displayClientMessage(Component.translatable("soulsend.mini." + k, a), true); }
    private static boolean podeAgir(ServerPlayer p) {
        return !Estoque.ocupado(p) && Stun.canAttack(p) && !Freeze.isFrozen(p) && !Defense.isGuarding(p) && !PowerLogic.sealed(p) && !Estoque.selado(p) && !Dama.noDuelo(p);
    }
    /** Dá pra mexer no corpo dele: não está no meio de nada. */
    private static boolean solto(ServerPlayer p) { return !Estoque.ocupado(p) && !Freeze.isFrozen(p) && !Stun.is(p) && !p.isPassenger() && !Dama.noDuelo(p); }
    private static boolean clarao(ServerPlayer p) { return p.getData(ModAttachments.POWER).power.equals("clarao"); }

    private static void chama(ServerPlayer p) {
        if (!clarao(p) || !podeAgir(p)) return;
        Reg r = REGS.get(p.getUUID());
        if (r != null && (r.com == null || r.com.equals(p.getUUID()))) return;
        Arma.falta(p, 0);
        ServerPlayer com = r == null ? null : jogador(p.server, r.com);
        if (com == null || com.level() != p.level() || com.distanceToSqr(p) > PUXA * PUXA) {
            GolpesMini.chama(p).em(GolpesMini.CHEGA, () -> entrega(p.getUUID(), p));
            return;
        }
        // tirar da mão dele no meio de um golpe do mini deixaria a cena sem machado
        if (Atos.vivos().stream().anyMatch(a -> a.dono == com && a.mandaNoCorpo() && a.cena.quem().equals("cla"))) {
            avisa(p, "usando", com.getDisplayName());
            return;
        }
        double voo = GolpesMini.voo(p, com, 30, .35);
        Ato a = GolpesMini.puxa(p, com, solto(com), voo);
        a.em(GolpesMini.SAI, () -> {
            voa(p.getUUID(), p.server, voo);
            tira(com);
        });
        a.em(GolpesMini.SAI + voo, () -> entrega(p.getUUID(), p));
    }
    private static void devolve(ServerPlayer p) {
        if (!clarao(p) || !podeAgir(p)) return;
        Reg r = REGS.get(p.getUUID());
        if (r == null || r.com == null) return;
        if (!r.com.equals(p.getUUID())) {
            ServerPlayer com = jogador(p.server, r.com);
            avisa(p, "com", com == null ? "" : com.getDisplayName());
            return;
        }
        Arma.falta(p, 0);
        GolpesMini.devolve(p).em(GolpesMini.SOBE, () -> {
            REGS.remove(p.getUUID());
            tira(p);
        });
    }
    private static void da(ServerPlayer p, int quem) {
        Reg r = REGS.get(p.getUUID());
        if (!clarao(p) || r == null || !p.getUUID().equals(r.com) || !podeAgir(p) || !(p.level().getEntity(quem) instanceof ServerPlayer pra) || pra == p || !pra.isAlive() || pra.isSpectator() || pra.distanceTo(p) > DA + 3) return;
        if (!Grupo.juntos(p, pra)) avisa(p, "so_grupo");
        else if (Personagens.qual(pra).isEmpty()) avisa(p, "ninguem", pra.getDisplayName());
        else if (comigo(pra)) avisa(p, "ja_tem", pra.getDisplayName());
        else {
            Arma.falta(p, 0);
            double voo = GolpesMini.voo(p, pra, 22, .3);
            Ato a = GolpesMini.larga(p, pra, solto(pra), voo);
            a.em(GolpesMini.LARGA, () -> {
                voa(p.getUUID(), p.server, voo + 1);
                tira(p);
            });
            a.em(GolpesMini.LARGA + .68 + voo, () -> {
                // no meio do voo ele pode ter morrido ou saído do grupo: aí o mini volta pro céu sozinho
                if (!pra.isAlive() || pra.hasDisconnected() || !Grupo.juntos(p, pra) || comigo(pra)) return;
                entrega(p.getUUID(), pra);
                avisa(pra, "recebeu", p.getDisplayName());
            });
        }
    }
    /** O item sai já, sem esperar a conferência. */
    private static void tira(ServerPlayer p) {
        Inventory v = p.getInventory();
        for (int i = 0; i < v.getContainerSize(); i++) if (eh(v.getItem(i))) v.setItem(i, ItemStack.EMPTY);
        if (noKit(p.getData(ModAttachments.POWER).power)) larga(p);
    }

    // ---------- as técnicas dele ----------

    static void alterna(ServerPlayer p) {
        String agora = p.getData(ModAttachments.POWER).power;
        if (!emprestado(p) || agora.isEmpty() || !p.isAlive()) return;
        if (Estoque.ocupado(p)) {
            QUERENDO.put(p.getUUID(), p.server.getTickCount() + 30);
            return;
        }
        if (noKit(agora)) {
            larga(p);
            return;
        }
        ANTES.put(p.getUUID(), agora);
        Estoque.veste(p, KIT + Personagens.qual(p));
        escudoNaEsquerda(p);
        naMao(p);
    }
    /** Volta pras técnicas dele. */
    private static void larga(ServerPlayer p) {
        String dele = sem(p.getData(ModAttachments.POWER).power), antes = ANTES.remove(p.getUUID());
        Estoque.veste(p, antes != null && (antes.equals(dele) || dele.equals("fim") && Estoque.ehFim(antes)) ? antes : dele);
    }
    /** Antes de um golpe sair. true = a tecla já foi cuidada. */
    static boolean antes(ServerPlayer p, int tecla) {
        String poder = p.getData(ModAttachments.POWER).power;
        if (sem(poder).equals("vanguarda") && (tecla == PowerData.SLOT_SHIFT || tecla == PowerData.SLOT_SHIFT + 1)) {
            // sem o mini, o Shift não muda nada
            if (!comigo(p)) {
                PowerLogic.tryUse(p, tecla - PowerData.SLOT_SHIFT);
                return true;
            }
            if (Arma.longe(p)) return false;
            escudoNaEsquerda(p);
            naMao(p);
        } else if (noKit(poder) && tecla < 3) {
            escudoNaEsquerda(p);
            naMao(p);
        }
        return false;
    }
}
