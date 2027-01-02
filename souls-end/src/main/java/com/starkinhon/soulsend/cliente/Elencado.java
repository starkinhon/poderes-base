package com.starkinhon.soulsend.cliente;

import java.util.List;

import com.starkinhon.soulsend.Mini;
import com.starkinhon.soulsend.SoulsEnd;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/** O que as telas sabem de cada um dos seis: cor, pele, pose e golpes (na ordem da lista). */
record Elencado(String id, double matiz, double tom, int[][] cor, boolean fino, Pose pose, List<Golpe> golpes) {
    /** slot = o da base (0-3 Z X C V, 7 B, 8-12 com Shift); segura = o outro jeito da mesma tecla: segurando, ou (com Shift) a Recusa do Fim quando a vida chega no fim. */
    record Golpe(String arte, int slot, boolean segura, String texto) {
        /** A tecla do mini machado, que não é de golpe nenhum da base. */
        static final int MINI = -1;
        ResourceLocation icone() { return tex("ic/" + arte); }
        /** A hora em que essa técnica chega nas teclas do Fim durante o roubo, em segundos da cena. */
        static double chega(int i) { return 2.75 + .95 * i + 1.35 + .55; }
        ResourceLocation cena() { return tex("ce/" + arte); }
        Component nome() { return Component.translatable(texto); }
        Component desc() { return Component.translatable(texto + ".desc"); }
    }
    /** Graus: braço direito e esquerdo {x, y, z}, pernas {x, z} e a cabeça. */
    record Pose(double[] bd, double[] be, double[] pd, double[] pe, double c) {}

    static final Pose PARADO = new Pose(new double[]{3, 0, 4}, new double[]{-3, 0, 4}, new double[]{-3, 2}, new double[]{3, 2}, 0);
    static final List<Elencado> TODOS = List.of(
            um("fim", 128, .62, false, new Pose(new double[]{8, 0, 22}, new double[]{8, 0, 22}, new double[]{-5, 8}, new double[]{5, 8}, -6), "fim_canhao 0", "fim_chuva 0 s", "fim_devora 8", "fim_congela 1", "fim_apaga 9", "fim_agarra 2", "fim_passo 10", "fim_decreto 7", "fim_sifao 12", "fim_portais 3", "fim_rompe 11", "fim_recusa 11 fim"),
            um("clarao", 212, .62, false, new Pose(new double[]{50, 44, 0}, new double[]{44, -46, 0}, new double[]{-4, 5}, new double[]{4, 5}, 0), "cla_z 0", "cla_x 1", "cla_c 2", "cla_b 7", "cla_v 3", "cla_h -1"),
            um("vanguarda", 216, .24, false, new Pose(new double[]{62, 16, 0}, new double[]{76, -34, 0}, new double[]{-16, 6}, new double[]{16, 6}, 0), "van_z 0", "van_x 1", "van_c 2", "van_b 7", "van_v 3", "van_sz 8", "van_sx 9"),
            um("mestre", 224, .72, false, new Pose(new double[]{150, -20, 0}, new double[]{-6, 0, 14}, new double[]{-10, 8}, new double[]{12, 8}, 8), "mes_z 0", "mes_zg 8", "mes_x 1", "mes_c 2", "mes_b 7", "mes_v 3"),
            um("trapaceiro", 152, .5, false, new Pose(new double[]{72, -36, 0}, new double[]{-28, 0, 10}, new double[]{-6, 6}, new double[]{8, 6}, -10), "tra_z 0", "tra_x 1", "tra_x 9", "tra_c 2", "tra_b 7", "tra_v 3"),
            um("dama", 204, .5, true, new Pose(new double[]{64, 12, 0}, new double[]{58, -10, 0}, new double[]{-3, 3}, new double[]{3, 3}, 0), "dama_z 0", "dama_x 1", "dama_x2 9", "dama_c 2", "dama_c2 2 s", "dama_c3 10", "dama_v 3"));

    private static Elencado um(String id, double h, double s, boolean fino, Pose pose, String... golpes) {
        return new Elencado(id, h, s, Papel.rampa(h, s), fino, pose, java.util.Arrays.stream(golpes).map(g -> {
            String[] q = g.split(" ");
            boolean segura = q.length > 2;
            return new Golpe(q[0], Integer.parseInt(q[1]), segura, "soulsend.golpe." + id + "." + (segura ? q[2].equals("s") ? "segura_" : q[2] + "_" : "") + q[1]);
        }).toList());
    }
    static ResourceLocation tex(String n) { return ResourceLocation.fromNamespaceAndPath(SoulsEnd.ID, "textures/telas/" + n + ".png"); }
    /** Os kits roubados: o Fim, com os golpes do dono nas cores dele. */
    private static final java.util.Map<String, Elencado> ROUBADOS = new java.util.HashMap<>();
    static Elencado de(String id) {
        if (id.startsWith("fim_")) return ROUBADOS.computeIfAbsent(id, k -> {
            Elencado dono = de(k.substring(4)), fim = TODOS.get(0);
            return dono == null ? null : new Elencado(k, fim.matiz, fim.tom, fim.cor, false, fim.pose, dono.golpes.stream().filter(g -> g.slot != Golpe.MINI && !g.arte.startsWith("van_s")).map(g -> new Golpe("r" + g.arte, g.slot, g.segura, g.texto)).toList());
        });
        if (Mini.noKit(id)) return ROUBADOS.computeIfAbsent(id, k -> {
            Elencado dono = de(Mini.sem(k)), cla = TODOS.get(1);
            List<Golpe> l = new java.util.ArrayList<>();
            for (int i = 0; i < 3; i++) l.add(new Golpe("mini_" + "zxc".charAt(i), i, false, "soulsend.golpe.mini." + i));
            if (dono != null) for (Golpe g : dono.golpes) if (g.arte.startsWith("van_s")) l.add(g);
            return dono == null ? null : new Elencado(k, cla.matiz, cla.tom, cla.cor, dono.fino, dono.pose, l);
        });
        for (Elencado e : TODOS) if (e.id.equals(id)) return e;
        return null;
    }
    int lugar() { return TODOS.indexOf(this); }
    Component nome() { return Component.translatable(Mini.noKit(id) ? "item.soulsend.mini_machado" : "power.poderes." + id); }
    Component frase() { return Component.translatable("power.poderes." + id + ".desc"); }
    ResourceLocation pele() { return ResourceLocation.fromNamespaceAndPath(SoulsEnd.ID, "textures/entity/" + (id.startsWith("fim_") ? "fim" : Mini.sem(id)) + ".png"); }
    /** O golpe de uma tecla; null = ele não tem. */
    Golpe golpe(int slot) {
        for (Golpe g : golpes) if (g.slot == slot && !g.segura) return g;
        return null;
    }
}
