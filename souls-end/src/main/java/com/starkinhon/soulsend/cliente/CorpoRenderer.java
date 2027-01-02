package com.starkinhon.soulsend.cliente;

import java.lang.reflect.Field;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CompletableFuture;

import org.joml.Quaternionf;
import org.joml.Vector3f;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.starkinhon.poderes.client.teatro.Teatro;
import com.starkinhon.poderes.teatro.Arr;
import com.starkinhon.poderes.teatro.Jo;
import com.starkinhon.poderes.teatro.Q;
import com.starkinhon.poderes.teatro.V3;
import com.starkinhon.poderes.teatro.jogo.Ensaio;
import com.starkinhon.soulsend.Corpo;
import com.starkinhon.soulsend.SoulsEnd;
import com.starkinhon.soulsend.gerado.fim.Golpes_decreto;
import com.starkinhon.soulsend.gerado.fim.Golpes_ragdoll;
import com.starkinhon.soulsend.gerado.fim.Tudo;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

/** O corpo no chão. A queda é a da prévia (golpes/ragdoll.js, traduzido), então quando o Decreto começa ele está exatamente na mesma posição. */
final class CorpoRenderer extends EntityRenderer<Corpo> {
    private static final float ESCALA = .9375f / 16;
    private static final double ATE = 7;
    private static final String[] PARTES = {"head", "body", "armR", "armL", "legR", "legL"};

    /** A conta da prévia, montada uma vez só e fora da linha principal. */
    private record Conta(Jo ragdoll, Jo guarda) {}
    private static CompletableFuture<Conta> conta;
    private static Conta conta() {
        if (conta == null) conta = CompletableFuture.supplyAsync(() -> {
            Tudo t = new Tudo();
            return new Conta(acha(Golpes_ragdoll.class, t.golpes_ragdoll, "Ragdoll_"), acha(Golpes_decreto.class, t.golpes_decreto, "GUARDA_"));
        }, net.minecraft.Util.backgroundExecutor());
        return conta.isDone() && !conta.isCompletedExceptionally() ? conta.join() : null;
    }
    /** O tradutor numera os nomes: procura pelo começo dele. */
    private static Jo acha(Class<?> c, Object de, String nome) {
        try {
            for (Field f : c.getDeclaredFields()) if (f.getType() == Jo.class && f.getName().startsWith(nome)) {
                f.setAccessible(true);
                return (Jo) f.get(de);
            }
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
        throw new IllegalStateException("a prévia do Fim não tem " + nome);
    }
    private static final class Queda {
        Jo conta, parado;
        /** Do jeito que a cena deixou. */
        double[] deixou;
    }
    private final WeakHashMap<Corpo, Queda> quedas = new WeakHashMap<>();
    private final PlayerModel<AbstractClientPlayer> grosso, fino;

    CorpoRenderer(EntityRendererProvider.Context c) {
        super(c);
        grosso = new PlayerModel<>(c.bakeLayer(ModelLayers.PLAYER), false);
        fino = new PlayerModel<>(c.bakeLayer(ModelLayers.PLAYER_SLIM), true);
        conta();
    }

    static PlayerSkin pele(Corpo c) {
        PlayerSkin s = Vestidos.pele(c.cara());
        if (s != null) return s;
        UUID id = c.quem() != null ? c.quem() : c.getUUID();
        var l = Minecraft.getInstance().getConnection();
        PlayerInfo i = l == null ? null : l.getPlayerInfo(id);
        return i != null ? i.getSkin() : DefaultPlayerSkin.get(id);
    }
    /** O corpo dessa pessoa já está no chão. */
    static boolean caido(LivingEntity e) {
        return !e.level().getEntities(SoulsEnd.tipoCorpo(), AABB.ofSize(e.position(), 32, 32, 32), c -> e.getUUID().equals(c.quem()) && c.idade(0) < 1200).isEmpty();
    }

    private Jo partes(Corpo c, float parcial) {
        Queda q = quedas.computeIfAbsent(c, k -> new Queda());
        if (q.parado == null && q.deixou != null) {
            q.parado = new Jo();
            for (int i = 0; i < 6; i++) {
                double[] d = java.util.Arrays.copyOfRange(q.deixou, i * 7, i * 7 + 7);
                Jo z = new Jo();
                z.p("p", new V3(d[0] - c.getX(), d[1] - c.getY(), d[2] - c.getZ()));
                z.p("q", new Q(d[3], d[4], d[5], d[6]));
                q.parado.p(PARTES[i], z);
            }
        }
        if (q.parado != null) return q.parado;
        if (q.conta == null) {
            Conta k = conta();
            if (k == null) return null;
            Vector3f v = c.empurrao(), g = c.giro();
            Jo o = new Jo();
            o.p("pose", k.guarda);
            o.p("x", 0.);
            o.p("z", 0.);
            o.p("yaw", c.rumo());
            o.p("t", 0.);
            o.p("sem", (double) c.semente());
            o.p("ve", new Arr((double) v.x, (double) v.y, (double) v.z));
            o.p("giro", new Arr((double) g.x, (double) g.y, (double) g.z));
            o.p("ate", ATE);
            q.conta = (Jo) Ensaio.chama(k.ragdoll, "simula", o);
        }
        double t = c.idade(parcial) / 20;
        Jo p = (Jo) Ensaio.chama(q.conta, "partes", Math.min(t, ATE));
        // parou de balançar: daqui pra frente é sempre a mesma pose
        if (t >= ATE) {
            q.parado = p;
            q.conta = null;
        }
        return p;
    }

    @Override public void render(Corpo c, float yaw, float parcial, PoseStack p, MultiBufferSource b, int luz) {
        if (c.falta() > 0) {
            double[] d = Teatro.corpoDoAlvo(c.cena(), parcial);
            if (d != null) quedas.computeIfAbsent(c, k -> new Queda()).deixou = d;
            return;
        }
        if (Teatro.emCena(c, parcial)) return;
        Jo o = partes(c, parcial);
        if (o == null) return;
        PlayerSkin s = pele(c);
        PlayerModel<AbstractClientPlayer> m = s.model() == PlayerSkin.Model.SLIM ? fino : grosso;
        ModelPart[][] l = {{m.head, m.hat}, {m.body, m.jacket}, {m.rightArm, m.rightSleeve}, {m.leftArm, m.leftSleeve}, {m.rightLeg, m.rightPants}, {m.leftLeg, m.leftPants}};
        VertexConsumer v = b.getBuffer(RenderType.entityTranslucent(s.texture()));
        for (int i = 0; i < 6; i++) {
            Jo q = (Jo) o.g(PARTES[i]);
            V3 a = (V3) q.g("p");
            Q g = (Q) q.g("q");
            p.pushPose();
            p.translate(a.x, a.y, a.z);
            p.mulPose(new Quaternionf(g.x, g.y, g.z, g.w));
            p.scale(ESCALA * 16, -ESCALA * 16, -ESCALA * 16);
            for (ModelPart z : l[i]) {
                z.setPos(0, 0, 0);
                z.setRotation(0, 0, 0);
                z.visible = true;
                z.render(p, v, luz, OverlayTexture.NO_OVERLAY);
            }
            p.popPose();
        }
        super.render(c, yaw, parcial, p, b, luz);
    }
    @Override public ResourceLocation getTextureLocation(Corpo c) { return pele(c).texture(); }
}
