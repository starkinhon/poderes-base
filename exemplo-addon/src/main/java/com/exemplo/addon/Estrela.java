package com.exemplo.addon;

import org.joml.Matrix4f;
import org.joml.Vector3f;

import com.starkinhon.poderes.client.fx.FxConfig;
import com.starkinhon.poderes.client.fx.palco.Ato;
import com.starkinhon.poderes.client.fx.palco.Malha;
import com.starkinhon.poderes.client.fx.palco.Sorte;
import com.starkinhon.poderes.client.fx.palco.Vals;

// O efeito grande do exemplo. As contas são as de ferramentas/previa-de-efeito-grande/efeito.js, na mesma ordem, e os
// shaders (assets/exemploaddon/fx/estrela) são os mesmos arquivos que a prévia abre.
public class Estrela extends Ato {
    static final float ESTOURA = 1.1f, FIM = 3, ATE = 11;

    private final Malha cacos = Malha.lasca(), chao = Malha.chao(), miolo = Malha.quadro();
    private final Vector3f centro = new Vector3f();
    private float est, some, luzMiolo;

    @Override
    public void nasce() {
        Sorte s = new Sorte(77);
        int n = 46;
        float[] a = new float[n * 4], b = new float[n * 4];
        for (int i = 0; i < n; i++) {
            float y = s.entre(-0.35f, 1), g = s.entre(0, 6.2832f), r = (float) Math.sqrt(Math.max(0, 1 - y * y));
            float grande = s.f() * s.f();
            float[] um = {(float) Math.cos(g) * r, y, (float) Math.sin(g) * r, s.f()};
            float[] dois = {s.entre(0.05f, 0.14f) + grande * 0.12f, s.entre(0.12f, 0.3f) + grande * 0.5f, s.entre(0.04f, 0.12f) + grande * 0.1f, s.entre(4, 11)};
            System.arraycopy(um, 0, a, i * 4, 4);
            System.arraycopy(dois, 0, b, i * 4, 4);
        }
        cacos.copias(a, b, null);
        centro.set(origem).add(0, 3, 0);
    }

    @Override
    public float fim() {
        return FIM;
    }

    @Override
    public void quadro() {
        float carga = suave(t / ESTOURA), depois = Math.max(0, t - ESTOURA), vivo = vivo(0.35f);
        est = prende(depois / (FIM - ESTOURA));
        some = (1 - suave(depois / 1.1f)) * vivo;
        float clarao = depois > 0 ? (float) Math.exp(-depois * 7) : 0;
        luzMiolo = depois > 0 ? clarao * 2.2f * vivo : carga * (1 + 0.12f * (float) Math.sin(t * 31)) * vivo;

        v.set("uCentro", centro).set("uCarga", carga).set("uEst", est).set("uDepois", depois).set("uVivo", vivo);
        volume = true;
        passos = est > 0 ? 44 : 36;
        bola.set(centro);
        raio = est > 0 ? 8 : 4;
        brilho = 0.35f;
        escuro = (depois > 0 ? 0.45f * (1 - suave(depois / 0.9f)) : 0.45f * carga) * vivo;
        float forca = (depois > 0 ? 0.9f * (1 - suave(depois / 1.6f)) + clarao * (FxConfig.on(FxConfig.REDUCED_FLASH) ? 0.3f : 1.4f) : 0.8f * carga) * vivo;
        luz(centro, 0.25f, 0.65f, 1.15f, forca, depois > 0 ? 22 : 13);
    }

    @Override
    public void solidos() {
        desenha("caco", cacos, Modo.SOLIDA, null);
    }

    @Override
    public void energia() {
        if (est > 0 && some > 0) {
            float raioOnda = ATE * 0.9f * freia(est * 1.7f, 3);
            desenha("onda", chao, Modo.SOMA, new Vals().set("uLugar", new Matrix4f().translation(centro.x, origem.y + 0.06f, centro.z).scale(ATE, 1, ATE))
                    .set("uOnda", raioOnda).set("uSome", some));
        }
        if (luzMiolo > 0.01f) {
            desenha("miolo", miolo, Modo.SOMA, new Vals().set("uTam", est > 0 ? 7 : 1.2f + 1.6f * luzMiolo).set("uLuzM", luzMiolo));
        }
    }

    @Override
    public void livra() {
        cacos.livra();
        chao.livra();
        miolo.livra();
    }
}
