package com.starkinhon.soulsend;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Uma casca da Dama: nada entra e nada sai. Para gente, tiro e dano, e conta onde cada coisa bateu (sempre no espaço do golpe). */
abstract class Barreira {
    static final List<Barreira> VIVAS = new ArrayList<>();

    final LivingEntity dona;
    Ato ato;
    boolean fechada;
    private final double alcance;
    private final Map<Entity, Vec3> antes = new HashMap<>();
    private int numero, mexeu = -99;

    Barreira(LivingEntity dona, double alcance) {
        this.dona = dona;
        this.alcance = alcance;
    }

    /** De que lado da casca fica: o sinal muda quando atravessa, e o tamanho é a distância até ela. */
    abstract double lado(Vec3 l);
    /** Esse ponto da superfície existe mesmo (a tela acaba nas beiradas). */
    boolean cobre(Vec3 l) { return true; }
    /** Pra onde é "fora" nesse ponto: o lado positivo. */
    abstract Vec3 fora(Vec3 l);
    abstract Vec3 meio();
    /** forca: 0 = só alguém esbarrando. */
    abstract void bateu(Vec3 l, double forca);

    void fecha() {
        fechada = true;
        antes.clear();
        VIVAS.add(this);
    }
    void abre() {
        fechada = false;
        VIVAS.remove(this);
    }

    /** O número do próximo impacto, pra revezar os lugares da lista da cena. */
    int proximo(int quantos) { return numero++ % quantos; }

    void tick() {
        if (!fechada) return;
        Vec3 m = ato.ponto(meio().x, meio().y, meio().z);
        for (Entity e : ato.mundo.getEntities((Entity) null, AABB.ofSize(m, alcance * 2, alcance * 2, alcance * 2), e -> (e instanceof LivingEntity || e instanceof Projectile) && e.isAlive() && !e.isSpectator())) {
            Vec3 o = ato.cena.praGolpe(e.position().add(0, e.getBbHeight() * .5, 0));
            if (e instanceof Projectile) {
                Vec3 v = ato.cena.praGolpe(e.position().add(e.getDeltaMovement()).add(0, e.getBbHeight() * .5, 0)), b = antes.getOrDefault(e, o);
                Vec3 p = cruza(b, v);
                if (p != null) {
                    bateu(p, Math.max(8, e.getDeltaMovement().length() * 6));
                    e.discard();
                } else antes.put(e, o);
                continue;
            }
            Vec3 b = antes.get(e);
            if (b == null) {
                antes.put(e, o);
                continue;
            }
            Vec3 p = cruza(b, o);
            if (p == null) {
                antes.put(e, o);
                continue;
            }
            // um golpe que ia levando alguém através dela para aqui
            for (Ato a : List.copyOf(Atos.vivos())) if (a != ato) {
                if (a.dono == e) a.corta();
                else if (a.alvo == e) a.escapou();
            }
            double s = lado(b) < 0 ? -1 : 1;
            Vec3 f = fora(p).scale(s), volta = p.add(f.scale(.55)), d = ato.ponto(volta.x, volta.y, volta.z).subtract(0, e.getBbHeight() * .5, 0), n = ato.ponto(f.x, f.y, f.z).subtract(ato.cena.origem());
            d = new Vec3(d.x, Math.max(d.y, e.getY()), d.z);
            if (e instanceof ServerPlayer q) q.teleportTo(d.x, d.y, d.z);
            else e.setPos(d);
            e.setDeltaMovement(n.scale(.22).add(0, Math.min(0, e.getDeltaMovement().y), 0));
            e.hurtMarked = true;
            antes.put(e, volta);
            if (ato.tick() - mexeu > 7) {
                mexeu = ato.tick();
                bateu(p, 0);
            }
        }
        antes.keySet().removeIf(e -> e.isRemoved());
    }

    /** Onde o caminho de a até b fura a casca, ou null. */
    private Vec3 cruza(Vec3 a, Vec3 b) {
        int n = Math.max(1, Math.min(90, (int) Math.ceil(a.distanceTo(b) * 2)));
        Vec3 p = a;
        double s = lado(a);
        for (int i = 1; i <= n; i++) {
            Vec3 q = a.lerp(b, (double) i / n);
            double z = lado(q);
            if (s < 0 != z < 0) {
                Vec3 x = p.lerp(q, Math.abs(s) / Math.max(1e-6, Math.abs(s) + Math.abs(z)));
                if (cobre(x)) return x;
            }
            p = q;
            s = z;
        }
        return null;
    }

    /** Um dano ia passar por uma delas: ela engole. */
    static boolean barra(LivingEntity quem, LivingEntity vitima, double dano, Entity tiro) {
        for (Barreira b : List.copyOf(VIVAS)) {
            if (b.ato.mundo != vitima.level()) continue;
            Vec3 p = b.cruza(b.ato.cena.praGolpe(tiro != null ? tiro.position() : quem.getEyePosition()), b.ato.cena.praGolpe(vitima.position().add(0, vitima.getBbHeight() * .5, 0)));
            if (p == null) continue;
            b.bateu(p, Math.max(6, dano / Regras.forca(quem)));
            return true;
        }
        return false;
    }
}
