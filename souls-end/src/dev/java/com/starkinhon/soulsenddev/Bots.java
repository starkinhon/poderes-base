package com.starkinhon.soulsenddev;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.UUID;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.logging.LogUtils;
import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Melee;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.combat.Tasks;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;
import com.starkinhon.poderes.teatro.jogo.Atos;

import io.netty.channel.embedded.EmbeddedChannel;
import net.minecraft.commands.Commands;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketSendListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.registration.NetworkRegistry;

/**
 * Jogadores de mentira, pra luta de muita gente caber numa máquina só. Pro servidor são jogadores como qualquer outro: entram, morrem, renascem,
 * formam grupo e usam os golpes pelo mesmo caminho da tecla.
 * /bot entra (nome) (personagem) · sai (nome) · manda (nome) (comando) · usa (nome) (tecla) (ticks) · olha (nome) (pra quem) · luta (nome) 0|1 · conta
 */
final class Bots {
    private Bots() {}
    private static final org.slf4j.Logger LOG = LogUtils.getLogger();
    static final Map<String, int[]> TECLAS = Map.of("fim", new int[]{0, 0, 1, 2, 3, 7, 8, 9, 10, 11, 12}, "clarao", new int[]{0, 1, 2, 3, 7}, "vanguarda", new int[]{0, 1, 2, 3, 7}, "mestre", new int[]{0, 1, 2, 3, 7, 8},
            "dama", new int[]{0, 1, 2, 2, 3, 9, 10}, "trapaceiro", new int[]{0, 1, 2, 3, 7, 9});

    private static final class Bot {
        final String nome, cara;
        ServerPlayer p;
        boolean luta, fora;
        int morto, espera = 40, segura = -1, parado, guarda, lado = 1;
        Vec3 antes = Vec3.ZERO;
        Bot(String nome, String cara) { this.nome = nome; this.cara = cara; }
    }
    private static final Map<String, Bot> BOTS = new LinkedHashMap<>();
    private static final Random R = new Random(11);
    private static final Map<String, double[]> CONTA = new TreeMap<>();
    private static final Map<Integer, String> VISTOS = new HashMap<>();

    /** -Pbots=<arquivo>: "tick comando" por linha, feito pelo servidor sozinho, sem nenhum jogador de verdade. */
    private static void roteiro(MinecraftServer s, List<String> l) {
        for (String q : l) {
            String[] x = q.split(" ", 2);
            if (x.length == 2 && !q.startsWith("#") && Integer.parseInt(x[0]) == s.getTickCount()) s.getCommands().performPrefixedCommand(s.createCommandSourceStack().withPosition(new Vec3(140000.5, -60, .5)), x[1]);
        }
    }
    static void liga() {
        String f = System.getProperty("soulsend.bots");
        if (f != null) {
            List<String> l;
            try {
                l = java.nio.file.Files.readAllLines(java.nio.file.Path.of(f));
            } catch (java.io.IOException e) {
                throw new IllegalStateException(e);
            }
            NeoForge.EVENT_BUS.addListener((ServerTickEvent.Pre e) -> roteiro(e.getServer(), l));
        }
        NeoForge.EVENT_BUS.addListener(Bots::comandos);
        NeoForge.EVENT_BUS.addListener((ServerTickEvent.Post e) -> tick(e.getServer()));
        NeoForge.EVENT_BUS.addListener((LivingDamageEvent.Post e) -> {
            if (!(e.getEntity() instanceof ServerPlayer v) || BOTS.isEmpty()) return;
            Entity q = e.getSource().getEntity();
            String de = q == null ? e.getSource().getMsgId() : q.getName().getString();
            soma("dano " + de + " > " + v.getName().getString() + (q != null && Combat.friendly(q, v) ? " AMIGO" : ""), e.getNewDamage());
        });
        NeoForge.EVENT_BUS.addListener((LivingDeathEvent e) -> {
            if (e.getEntity() instanceof ServerPlayer v && !BOTS.isEmpty()) soma("morte " + v.getName().getString() + " por " + (e.getSource().getEntity() == null ? e.getSource().getMsgId() : e.getSource().getEntity().getName().getString()), 1);
        });
    }
    /** O mini machado: 0 chama ou puxa, 1 devolve, 2 dá pra quem, 3 TAB. */
    private static int mini(com.mojang.brigadier.context.CommandContext<net.minecraft.commands.CommandSourceStack> c, String quem) {
        Entity q = quem.isEmpty() ? null : c.getSource().getServer().getPlayerList().getPlayerByName(quem);
        com.starkinhon.soulsend.Mini.tecla(BOTS.get(StringArgumentType.getString(c, "nome")).p, IntegerArgumentType.getInteger(c, "o"), q == null ? -1 : q.getId());
        return 1;
    }
    private static void soma(String k, double v) { double[] c = CONTA.computeIfAbsent(k, x -> new double[2]); c[0]++; c[1] += v; }

    private static void entra(MinecraftServer s, String nome, String cara, Vec3 onde) {
        GameProfile g = new GameProfile(net.minecraft.core.UUIDUtil.createOfflinePlayerUUID(nome), nome);
        ServerPlayer p = new ServerPlayer(s, s.overworld(), g, ClientInformation.createDefault());
        Connection c = new Connection(PacketFlow.SERVERBOUND) {
            @Override public void send(Packet<?> q, PacketSendListener l, boolean f) {}
        };
        new EmbeddedChannel(c);
        NetworkRegistry.configureMockConnection(c);
        s.getPlayerList().placeNewPlayer(c, p, new CommonListenerCookie(g, 0, ClientInformation.createDefault(), false));
        p.setGameMode(GameType.SURVIVAL);
        p.teleportTo(onde.x, onde.y, onde.z);
        Bot b = new Bot(nome, cara);
        b.p = p;
        BOTS.put(nome, b);
        manda(b, (alma(b) ? "soul escolher " + cara.substring(5) : "poderes escolher " + cara));
    }
    private static void manda(Bot b, String q) { b.p.server.getCommands().performPrefixedCommand(b.p.createCommandSourceStack().withPermission(4), q); }

    /** "alma_goku" = um jogador com uma alma do Souls. */
    private static boolean alma(Bot b) { return b.cara.startsWith("alma_"); }
    /** A tecla, pelo mesmo caminho do pacote que o cliente manda. */
    private static void usa(Bot b, int slot, int ticks) {
        b.p.getData(ModAttachments.POWER).abilityHeld = true;
        b.segura = ticks;
        if (alma(b)) {
            // o Souls instalado junto: a tecla dele, sem este projeto precisar dele pra compilar
            try {
                Class.forName("com.starkinhon.battlegroundsmod.power.PowerLogic").getMethod("tryUse", ServerPlayer.class, int.class).invoke(null, b.p, slot);
            } catch (ReflectiveOperationException e) {
                LOG.error("[BOT] a alma não usou", e);
            }
            return;
        }
        boolean preso = Stun.is(b.p);
        Tasks.as(b.p, () -> { if (!Atos.tecla(b.p, slot)) PowerLogic.tryUse(b.p, slot); });
        if (!b.luta) LOG.info("[USA] {} tecla {}: {}, {}", b.nome, slot, preso ? "atordoado" : "solto", b.p.getData(ModAttachments.POWER).lastCastTime == b.p.level().getGameTime() ? "saiu" : "não saiu");
    }
    private static void olha(ServerPlayer p, Vec3 d, float erro) {
        Vec3 v = d.subtract(p.getEyePosition());
        p.setYRot((float) Math.toDegrees(Math.atan2(-v.x, v.z)) + erro);
        p.setXRot((float) -Math.toDegrees(Math.atan2(v.y, v.horizontalDistance())));
        p.setYHeadRot(p.getYRot());
    }

    private static void tick(MinecraftServer s) {
        if (BOTS.isEmpty()) return;
        for (Atos.Ato a : Atos.vivos()) if (VISTOS.put(a.cena.id(), "") == null) soma("golpe " + a.cena.quem() + "." + a.cena.golpe() + " de " + a.dono.getName().getString(), 1);
        for (Bot b : BOTS.values()) {
            ServerPlayer p = b.p;
            if (!p.isAlive()) {
                if (++b.morto == 30) {
                    b.p = s.getPlayerList().respawn(p, false, Entity.RemovalReason.KILLED);
                    b.p.connection.player = b.p;
                    b.morto = 0;
                    ServerPlayer perto = s.getPlayerList().getPlayers().stream().filter(q -> q != b.p && q.isAlive() && q.getY() > q.level().getMinBuildHeight()).findFirst().orElse(b.p);
                    b.p.teleportTo(perto.getX() + R.nextInt(17) - 8, perto.getY() + 1, perto.getZ() + R.nextInt(17) - 8);
                    LOG.info("[BOT] {} renasceu como {}", b.nome, b.p.getData(ModAttachments.POWER).power);
                }
                continue;
            }
            if (b.segura >= 0 && b.segura-- == 0) p.getData(ModAttachments.POWER).abilityHeld = false;
            if (b.luta && p.isAlive()) luta(b);
            p.doTick();
            p.serverLevel().getChunkSource().move(p);
            boolean fora = p.getY() < p.level().getMinBuildHeight() - 1 || Double.isNaN(p.getX());
            if (fora && !b.fora) LOG.info("[BOT] FORA {} {} veio de {} vel {} golpes {}", b.nome, p.position(), b.antes, p.getDeltaMovement(), vivos());
            if (fora && !b.fora) {
                LOG.info("[BOT] FORA quem segura: {}", Freeze.holder(p));
                for (Atos.Ato a : Atos.vivos()) LOG.info("[BOT] FORA golpe {} {}@{} origem {} giro {} dono {} em {} leva dono {} alvo {} pares {}", a.dono.getName().getString(), a.cena.golpe(), a.agora(), a.cena.origem(), a.cena.giro(), a.mandaNoCorpo(), a.dono.position(), a.lugarDono(), a.alvo == null ? "" : a.lugarAlvo(), a.cena.pares());
            }
            b.fora = fora;
            b.antes = p.position();
            // mais de 25 s sem conseguir agir é alguém que um golpe esqueceu de soltar
            boolean preso = Freeze.isFrozen(p) || Stun.real(p) || p.getData(ModAttachments.POWER).busyTicks > 0 || Freeze.holds(p);
            if (b.luta) soma("tempo " + b.nome + (Stun.is(p) ? " atordoado" : preso ? " no golpe" : " livre"), .05);
            b.parado = preso ? b.parado + 1 : 0;
            if (b.parado == 500 || b.parado == 900) LOG.info("[BOT] PRESO {} há {} ticks: congelado {} atordoado {} ocupado {} golpes " + vivos(), b.nome, b.parado, Freeze.isFrozen(p), Stun.real(p), p.getData(ModAttachments.POWER).busyTicks);
        }
    }
    private static String vivos() { return Atos.vivos().stream().map(a -> a.dono.getName().getString() + ":" + a.cena.quem() + "." + a.cena.golpe() + "@" + String.format(java.util.Locale.ROOT, "%.2f", a.agora()) + (a.alvo == null ? "" : ">" + a.alvo.getName().getString())).toList().toString(); }
    private static void luta(Bot b) {
        ServerPlayer p = b.p;
        ServerPlayer v = p.serverLevel().players().stream().filter(q -> q != p && Combat.isTarget(q, p)).min(Comparator.comparingDouble(p::distanceToSqr)).orElse(null);
        if (v == null) {
            p.zza = p.xxa = 0;
            return;
        }
        boolean livre = !Freeze.isFrozen(p) && !Stun.is(p);
        if (livre || p.getData(ModAttachments.POWER).abilityHeld) olha(p, v.getEyePosition().add(0, -.4, 0), (float) R.nextGaussian() * 3);
        double d = p.distanceTo(v);
        if (R.nextInt(30) == 0) b.lado = -b.lado;
        p.setSprinting(livre && d > 5);
        p.setSpeed((float) p.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED));
        p.zza = livre ? d > 3 ? 1 : -.2f : 0;
        p.xxa = livre ? .5f * b.lado : 0;
        p.setJumping(livre && (p.horizontalCollision || R.nextInt(50) == 0));
        if (b.guarda > 0 && --b.guarda == 0) Tasks.as(p, () -> Defense.setGuard(p, false));
        if (--b.espera > 0) return;
        b.espera = 8 + R.nextInt(26);
        int q = R.nextInt(100);
        if (q < 50) {
            int[] l = TECLAS.getOrDefault(b.cara, new int[]{0, 1, 2, 3});
            usa(b, l[R.nextInt(l.length)], R.nextInt(3) == 0 ? 20 + R.nextInt(50) : 3);
        } else if (q < 90 && d < 5) {
            b.espera = 7;
            Tasks.as(p, () -> Melee.punch(p, null));
        } else if (b.guarda == 0) {
            b.guarda = 15;
            Tasks.as(p, () -> Defense.setGuard(p, true));
        }
    }

    private static void comandos(RegisterCommandsEvent e) {
        var nome = StringArgumentType.word();
        e.getDispatcher().register(Commands.literal("bot").requires(s -> s.hasPermission(2))
                .then(Commands.literal("entra").then(Commands.argument("nome", nome).then(Commands.argument("cara", nome).executes(c -> { entra(c.getSource().getServer(), StringArgumentType.getString(c, "nome"), StringArgumentType.getString(c, "cara"), c.getSource().getPosition()); return 1; }))))
                .then(Commands.literal("sai").then(Commands.argument("nome", nome).executes(c -> {
                    Bot b = BOTS.remove(StringArgumentType.getString(c, "nome"));
                    c.getSource().getServer().getPlayerList().remove(b.p);
                    return 1;
                })))
                .then(Commands.literal("manda").then(Commands.argument("nome", nome).then(Commands.argument("o", StringArgumentType.greedyString()).executes(c -> { manda(BOTS.get(StringArgumentType.getString(c, "nome")), StringArgumentType.getString(c, "o")); return 1; }))))
                .then(Commands.literal("usa").then(Commands.argument("nome", nome).then(Commands.argument("tecla", IntegerArgumentType.integer(0, 12)).then(Commands.argument("ticks", IntegerArgumentType.integer(0)).executes(c -> { usa(BOTS.get(StringArgumentType.getString(c, "nome")), IntegerArgumentType.getInteger(c, "tecla"), IntegerArgumentType.getInteger(c, "ticks")); return 1; })))))
                .then(Commands.literal("olha").then(Commands.argument("nome", nome).then(Commands.argument("quem", nome).executes(c -> { olha(BOTS.get(StringArgumentType.getString(c, "nome")).p, c.getSource().getServer().getPlayerList().getPlayerByName(StringArgumentType.getString(c, "quem")).getEyePosition(), 0); return 1; }))))
                .then(Commands.literal("luta").then(Commands.argument("nome", nome).then(Commands.argument("sim", IntegerArgumentType.integer(0, 1)).executes(c -> { BOTS.get(StringArgumentType.getString(c, "nome")).luta = IntegerArgumentType.getInteger(c, "sim") == 1; return 1; }))))
                .then(Commands.literal("junto").then(Commands.argument("nota", StringArgumentType.greedyString()).executes(c -> {
                    StringBuilder t = new StringBuilder();
                    for (Bot a : BOTS.values()) {
                        t.append(a.nome).append(' ').append(Math.round(100 * a.p.getHealth() / a.p.getMaxHealth())).append("%[");
                        for (Bot b : BOTS.values()) if (com.starkinhon.soulsend.Grupo.juntos(a.p, b.p)) t.append(b.nome).append(' ');
                        t.append("] ");
                    }
                    LOG.info("[JUNTO] {}: {} clones {}", StringArgumentType.getString(c, "nota"), t, c.getSource().getServer().overworld().getEntities(net.minecraft.world.level.entity.EntityTypeTest.forClass(com.starkinhon.soulsend.Clone.class), q -> true).size());
                    return 1;
                })))
                .then(Commands.literal("vida").then(Commands.argument("nome", nome).then(Commands.argument("por", IntegerArgumentType.integer(0, 100)).executes(c -> { ServerPlayer p = BOTS.get(StringArgumentType.getString(c, "nome")).p; int v = IntegerArgumentType.getInteger(c, "por"); if (v == 0) p.kill(); else p.setHealth(p.getMaxHealth() * v / 100); return 1; }))))
                .then(Commands.literal("trava").then(Commands.argument("nome", nome).then(Commands.argument("ticks", IntegerArgumentType.integer(1)).executes(c -> { Stun.apply(BOTS.get(StringArgumentType.getString(c, "nome")).p, IntegerArgumentType.getInteger(c, "ticks")); return 1; }))))
                // as armas: agachado + botão direito em outro; joga no chão o que está na mão; põe a arma da mão num baú; quem está com o quê
                .then(Commands.literal("empresta").then(Commands.argument("nome", nome).then(Commands.argument("quem", nome).executes(c -> {
                    ServerPlayer p = BOTS.get(StringArgumentType.getString(c, "nome")).p, q = BOTS.get(StringArgumentType.getString(c, "quem")).p;
                    p.setShiftKeyDown(true);
                    LOG.info("[ARMA] empresta: {}", p.getMainHandItem().interactLivingEntity(p, q, net.minecraft.world.InteractionHand.MAIN_HAND));
                    p.setShiftKeyDown(false);
                    return 1;
                }))))
                .then(Commands.literal("guarda").then(Commands.argument("nome", nome).then(Commands.argument("sim", IntegerArgumentType.integer(0, 1)).executes(c -> { com.starkinhon.poderes.combat.CombatMode.enter(BOTS.get(StringArgumentType.getString(c, "nome")).p); Defense.setGuard(BOTS.get(StringArgumentType.getString(c, "nome")).p, IntegerArgumentType.getInteger(c, "sim") == 1); return 1; }))))
                .then(Commands.literal("mini").then(Commands.argument("nome", nome).then(Commands.argument("o", IntegerArgumentType.integer(0, 3)).executes(c -> mini(c, "")).then(Commands.argument("quem", nome).executes(c -> mini(c, StringArgumentType.getString(c, "quem")))))))
                .then(Commands.literal("joga").then(Commands.argument("nome", nome).executes(c -> { BOTS.get(StringArgumentType.getString(c, "nome")).p.drop(true); return 1; })))
                .then(Commands.literal("mao").then(Commands.argument("nome", nome).then(Commands.argument("lugar", IntegerArgumentType.integer(0, 8)).executes(c -> { BOTS.get(StringArgumentType.getString(c, "nome")).p.getInventory().selected = IntegerArgumentType.getInteger(c, "lugar"); return 1; }))))
                .then(Commands.literal("agacha").then(Commands.argument("nome", nome).then(Commands.argument("sim", IntegerArgumentType.integer(0, 1)).executes(c -> { BOTS.get(StringArgumentType.getString(c, "nome")).p.setShiftKeyDown(IntegerArgumentType.getInteger(c, "sim") == 1); return 1; }))))
                .then(Commands.literal("dobra").then(Commands.argument("nome", nome).executes(c -> { ServerPlayer p = BOTS.get(StringArgumentType.getString(c, "nome")).p; p.getInventory().setItem(20, p.getMainHandItem().copy()); return 1; })))
                .then(Commands.literal("bau").then(Commands.argument("nome", nome).executes(c -> {
                    ServerPlayer p = BOTS.get(StringArgumentType.getString(c, "nome")).p;
                    var onde = p.blockPosition().above(3);
                    if (p.level().getBlockEntity(onde) instanceof net.minecraft.world.level.block.entity.ChestBlockEntity b) p.getInventory().setItem(p.getInventory().selected, b.removeItemNoUpdate(0));
                    else {
                        p.level().setBlockAndUpdate(onde, net.minecraft.world.level.block.Blocks.CHEST.defaultBlockState());
                        ((net.minecraft.world.level.block.entity.ChestBlockEntity) p.level().getBlockEntity(onde)).setItem(0, p.getInventory().removeItemNoUpdate(p.getInventory().selected));
                    }
                    return 1;
                })))
                .then(Commands.literal("armas").then(Commands.argument("nota", StringArgumentType.greedyString()).executes(c -> {
                    StringBuilder t = new StringBuilder();
                    for (Bot b : BOTS.values()) {
                        t.append(" | ").append(b.nome).append(' ').append(Math.round(b.p.getHealth())).append(" @").append(b.p.blockPosition().toShortString().replace(" ", "")).append(b.p.isAlive() ? "" : " morto").append(' ').append(b.p.getData(ModAttachments.POWER).power).append(" mao=").append(b.p.getInventory().selected).append(':');
                        for (int i = 0; i < b.p.getInventory().getContainerSize(); i++) if (!b.p.getInventory().getItem(i).isEmpty()) t.append(' ').append(i).append('=').append(b.p.getInventory().getItem(i).getItem());
                    }
                    for (var i : c.getSource().getServer().overworld().getEntities(net.minecraft.world.level.entity.EntityTypeTest.forClass(net.minecraft.world.entity.item.ItemEntity.class), q -> true)) t.append(" | chão ").append(i.getItem().getItem());
                    LOG.info("[ARMA] {}{}", StringArgumentType.getString(c, "nota"), t.toString().replace("soulsend:", "").replace("minecraft:", ""));
                    return 1;
                })))
                .then(Commands.literal("conta").executes(c -> {
                    CONTA.forEach((k, v) -> LOG.info("[CONTA] {} x{} = {}", k, (int) v[0], Math.round(v[1])));
                    CONTA.clear();
                    for (Bot b : BOTS.values()) LOG.info("[VIDA] {} tick {} invul {} {}/{} em {} poder {}", b.nome, b.p.tickCount, b.p.isInvulnerableTo(b.p.damageSources().generic()) + "/" + com.starkinhon.poderes.combat.Intangible.is(b.p) + "/" + b.p.hurt(b.p.damageSources().generic(), 5) + "/" + b.p.hasPermissions(2), b.p.getHealth(), b.p.getMaxHealth(), b.p.blockPosition().toShortString(), b.p.getData(ModAttachments.POWER).power);
                    return 1;
                })));
    }
}
