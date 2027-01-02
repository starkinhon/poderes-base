package com.starkinhon.soulsend;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.Combat;

import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.Vec3;

/**
 * Como os seis lutam quando estão sozinhos. No caótico é cada um por si. No normal os cinco são um time contra o Fim: nenhum golpe pega em
 * aliado, todos vão no mesmo alvo, e aqui eles combinam quem prende, quem solta a ult e quem precisa de ajuda. Um jogador com um dos seis
 * joga do lado do personagem dele.
 */
final class Time {
    private Time() {}

    // ---------- o modo ----------

    private static final class Modo extends SavedData {
        boolean equipe, frios;
        @Override public CompoundTag save(CompoundTag t, HolderLookup.Provider p) {
            t.putBoolean("equipe", equipe);
            t.putBoolean("frios", frios);
            return t;
        }
        static Modo le(CompoundTag t, HolderLookup.Provider p) {
            Modo m = new Modo();
            m.equipe = t.getBoolean("equipe");
            m.frios = t.getBoolean("frios");
            return m;
        }
    }
    private static Modo modo;
    private static Modo modo(MinecraftServer s) { return modo != null ? modo : (modo = s.overworld().getDataStorage().computeIfAbsent(new SavedData.Factory<>(Modo::new, Modo::le), "soulsend_modo")); }
    static boolean equipe() {
        MinecraftServer s = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        return s != null && modo(s).equipe;
    }
    static void poe(MinecraftServer s, boolean equipe) {
        modo(s).equipe = equipe;
        modo(s).setDirty();
        CC.clear();
        ULTS.clear();
        s.getPlayerList().broadcastSystemMessage(Component.translatable("soulsend.modo." + (equipe ? "normal" : "caotico")).withStyle(ChatFormatting.GOLD), false);
    }
    /** Se nesse mundo eles têm personalidade: humor, gestos e falas. Desligado, só lutam. */
    static boolean personalidade() {
        MinecraftServer s = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        return s == null || !modo(s).frios;
    }
    private static int personalidade(MinecraftServer s, boolean tem) {
        modo(s).frios = !tem;
        modo(s).setDirty();
        s.getPlayerList().broadcastSystemMessage(Component.translatable("soulsend.personalidade." + (tem ? "ligou" : "desligou")).withStyle(ChatFormatting.GOLD), false);
        return 1;
    }
    static LiteralArgumentBuilder<CommandSourceStack> personalidades() {
        return Commands.literal("personalidade").then(Commands.literal("liga").executes(c -> personalidade(c.getSource().getServer(), true))).then(Commands.literal("desliga").executes(c -> personalidade(c.getSource().getServer(), false)));
    }
    static void limpa() {
        modo = null;
        luta = null;
        Voz.limpa();
        CC.clear();
        ULTS.clear();
        RANCOR.clear();
    }

    // ---------- de que lado cada um está ----------

    /** 1 = o Fim, 0 = os cinco, -1 = ninguém. */
    private static int lado(String personagem) { return personagem.isEmpty() ? -1 : personagem.equals("fim") ? 1 : 0; }
    private static int lado(LivingEntity e) { return lado(Personagens.qual(e)); }
    static boolean juntos(Entity a, Entity b) {
        a = Grupo.manda(a);
        b = Grupo.manda(b);
        if (a == b || !(a instanceof Lutador) && !(b instanceof Lutador) || !Personagens.gente(a) || !Personagens.gente(b) || !equipe()) return false;
        int l = lado((LivingEntity) a);
        return l >= 0 && l == lado((LivingEntity) b);
    }
    /** No cliente: o vulto de um aliado escondido aparece pra quem é do lado dele. */
    static boolean amigoNoCliente(Lutador l, Player eu) { return l.equipe() && eu != null && lado(l.personagem()) == lado(Personagens.de(eu.getUUID())); }

    /** Os companheiros vivos no mesmo mundo, sem ele. */
    static List<LivingEntity> aliados(LivingEntity c) {
        List<LivingEntity> r = new ArrayList<>();
        if (c instanceof ServerPlayer p) r.addAll(Grupo.outros(p));
        if (equipe()) for (LivingEntity e : gente((ServerLevel) c.level())) if (e != c && !r.contains(e) && juntos(c, e)) r.add(e);
        return r;
    }
    static List<LivingEntity> gente(ServerLevel m) {
        List<LivingEntity> r = new ArrayList<>(m.players());
        r.addAll(lutadores(m));
        r.removeIf(e -> !e.isAlive());
        return r;
    }
    static List<Lutador> lutadores(ServerLevel m) {
        List<Lutador> r = new ArrayList<>();
        for (var t : SoulsEnd.LUTADORES.values()) r.addAll(m.getEntities(t.get(), Entity::isAlive));
        return r;
    }

    /** Quem bateu num deles vira inimigo por meio minuto, mesmo sem ser um dos seis. */
    private static final Map<UUID, Long> RANCOR = new HashMap<>();
    static void provocou(LivingEntity e) { if (e instanceof Player) RANCOR.put(e.getUUID(), e.level().getGameTime() + 600); }

    /** Esse aí é alguém pra ele brigar. */
    static boolean inimigo(Lutador l, LivingEntity e) {
        if (!Combat.isTarget(e, l) || e.level() != l.level() || Ocultos.esta(e) || e.isInvulnerable() || e instanceof Player p && p.isCreative()) return false;
        if (e instanceof Lutador) return true;
        if (e instanceof Clone c) return c.mestre() != l && !Combat.friendly(l, c);
        if (e instanceof ServerPlayer) return !equipe() || lado(e) >= 0 || RANCOR.getOrDefault(e.getUUID(), 0L) > e.level().getGameTime();
        return l.getLastHurtByMob() == e;
    }

    // ---------- o que o time combina ----------

    private record Conta(UUID quem, long ate) {}
    /** Alvo -> quem está prendendo ele, pra dois não gastarem a mesma coisa ao mesmo tempo. */
    private static final Map<UUID, Conta> CC = new HashMap<>();
    /** Lado -> a última ult dele. */
    private static final Map<Integer, Conta> ULTS = new HashMap<>();
    /** Num chefe, o time deixa passar um tempo entre um golpe que prende e o outro: preso sem parar, ele não luta. */
    private static final int FOLGA = 90;
    static boolean podePrender(Lutador l, LivingEntity alvo) {
        Conta c = CC.get(alvo.getUUID());
        return !equipe() || c == null || c.ate + (c.quem.equals(l.getUUID()) || Chefe.vidas(alvo) < 2 ? 0 : FOLGA) < l.level().getGameTime();
    }
    static void prende(Lutador l, LivingEntity alvo, int ticks) { if (equipe() && alvo != null) CC.put(alvo.getUUID(), new Conta(l.getUUID(), l.level().getGameTime() + ticks)); }
    /** Outro do time acabou de soltar a ult: a dele espera, a não ser que as duas combinem. */
    static boolean ultDoTime(Lutador l) {
        Conta c = ULTS.get(lado(l));
        return equipe() && c != null && !c.quem.equals(l.getUUID()) && c.ate > l.level().getGameTime();
    }
    static void soltouUlt(Lutador l) { if (equipe()) ULTS.put(lado(l), new Conta(l.getUUID(), l.level().getGameTime() + 90)); }

    static float vida(LivingEntity e) { return e.getHealth() / Math.max(1, e.getMaxHealth()); }

    // ---------- a luta pronta ----------

    private static final class Luta {
        ServerLevel m;
        Vec3 centro;
        boolean equipe;
        final List<Lutador> quem = new ArrayList<>();
    }
    private static Luta luta;
    private static final List<String> CINCO = List.of("vanguarda", "mestre", "clarao", "dama", "trapaceiro");
    /** Contra cinco o Fim entra esse tanto de tiers acima deles: com a mesma força, ele não derruba ninguém. */
    private static final int CONTAGEM = 60, RODA = 13, ACIMA = 2, VIDAS = 2;

    /** Os seis em volta de onde a pessoa está: em roda no caótico; no normal, o Fim de um lado e os cinco do outro. */
    private static int comeca(CommandSourceStack p, boolean equipe, int tier, int vidas) {
        ServerLevel m = p.getLevel();
        Vec3 frente = Vec3.directionFromRotation(0, p.getRotation().y);
        para(m);
        if (equipe() != equipe) poe(p.getServer(), equipe);
        luta = new Luta();
        luta.m = m;
        luta.equipe = equipe;
        Vec3 o = p.getPosition().add(frente.scale(RODA + 5));
        luta.centro = o;
        for (int i = 0; i < 6; i++) {
            String id = i == 5 ? "fim" : CINCO.get(i);
            double a = equipe ? i == 5 ? 0 : Math.toRadians(180 + (i - 2) * 24) : Math.toRadians(i * 60);
            Vec3 q = frente.yRot((float) (a + Math.PI / 2)).scale(RODA).add(o);
            Lutador l = nasce(m, id, q, i == 5 && equipe ? Math.max(0, tier - ACIMA) : tier, o);
            if (i == 5 && equipe) l.chefe(vidas);
            l.espera = CONTAGEM;
            luta.quem.add(l);
        }
        p.getServer().getPlayerList().broadcastSystemMessage(Component.translatable("soulsend.luta." + (equipe ? "normal" : "caotico")).withStyle(ChatFormatting.GREEN), false);
        return 1;
    }
    /** O meio da luta pronta: eles não deixam ela andar pra longe de quem está assistindo. null = luta solta. */
    static Vec3 centro(Lutador l) { return luta != null && luta.m == l.level() && luta.quem.contains(l) ? luta.centro : null; }
    static Lutador nasce(ServerLevel m, String id, Vec3 q, int tier, Vec3 olha) {
        Lutador l = SoulsEnd.LUTADORES.get(id).get().create(m);
        // o chão mais perto da altura de quem chamou
        double y = q.y;
        for (int i = 0; i <= 24; i++) {
            double t = Math.floor(q.y) + (i % 2 == 0 ? i / 2 : -(i + 1) / 2);
            if (m.noCollision(l, l.getDimensions(l.getPose()).makeBoundingBox(q.x, t, q.z)) && !m.noCollision(l, l.getDimensions(l.getPose()).makeBoundingBox(q.x, t - .1, q.z))) {
                y = t;
                break;
            }
        }
        float giro = Regras.giro(q, olha);
        l.moveTo(q.x, y, q.z, giro, 0);
        l.yBodyRot = l.yHeadRot = giro;
        l.getData(ModAttachments.POWER).tier = tier;
        m.addFreshEntity(l);
        return l;
    }
    static int para(ServerLevel m) {
        List<Lutador> l = lutadores(m);
        l.forEach(Entity::discard);
        luta = null;
        return l.size();
    }
    /** Quando sobra um lado só, a luta acabou e o chat diz quem ganhou. */
    static void tick(MinecraftServer s) {
        if (luta == null || s.getTickCount() % 10 != 0) return;
        List<Lutador> v = luta.quem.stream().filter(l -> l.isAlive() && !l.isRemoved()).toList();
        boolean acabou = luta.equipe ? v.stream().map(Time::lado).distinct().count() < 2 : v.size() < 2;
        if (!acabou) return;
        Component c = v.isEmpty() ? Component.translatable("soulsend.luta.ninguem") : luta.equipe && lado(v.get(0)) == 0 ? Component.translatable("soulsend.luta.time") : Component.translatable("soulsend.luta.ganhou", v.get(0).getDisplayName());
        s.getPlayerList().broadcastSystemMessage(c.copy().withStyle(ChatFormatting.GREEN), false);
        luta = null;
        v.forEach(l -> l.cabeca().voz.venceu());
    }

    static LiteralArgumentBuilder<CommandSourceStack> modos() {
        return Commands.literal("modo").then(Commands.literal("caotico").executes(c -> { poe(c.getSource().getServer(), false); return 1; })).then(Commands.literal("normal").executes(c -> { poe(c.getSource().getServer(), true); return 1; }));
    }
    static LiteralArgumentBuilder<CommandSourceStack> lutas() {
        var tier = Commands.argument("tier", IntegerArgumentType.integer(0, 10));
        var normal = Commands.argument("tier", IntegerArgumentType.integer(0, 10));
        return Commands.literal("luta")
                .then(Commands.literal("caotico").executes(c -> comeca(c.getSource(), false, 3, 0)).then(tier.executes(c -> comeca(c.getSource(), false, IntegerArgumentType.getInteger(c, "tier"), 0))))
                .then(Commands.literal("normal").executes(c -> comeca(c.getSource(), true, 3, VIDAS)).then(normal.executes(c -> comeca(c.getSource(), true, IntegerArgumentType.getInteger(c, "tier"), VIDAS))
                        .then(Commands.argument("vidas", IntegerArgumentType.integer(1, 10)).executes(c -> comeca(c.getSource(), true, IntegerArgumentType.getInteger(c, "tier"), IntegerArgumentType.getInteger(c, "vidas"))))))
                .then(Commands.literal("para").executes(c -> para(c.getSource().getLevel())));
    }
}
