package com.starkinhon.soulsend;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * O modo chefe, pra quem luta sozinho contra um time. Só vale em quem o comando ligou, até desligar ou o mundo fechar:
 * <ul>
 * <li>a vida é multiplicada (o dano e o tier continuam os mesmos);
 * <li>golpe fraco não trava: ele apanha andando e batendo. O forte ainda atordoa, mas depois de um vem um fôlego sem outro;
 * <li>o empurrão é pela metade;
 * <li>os golpes de {@link #MESMO_PRESO} saem mesmo apanhando ou atordoado, e soltam ele.
 * </ul>
 * O que segura o corpo dele dentro de uma cena (agarrão, duelo) continua valendo, senão a cena e o jogo se separariam.
 */
final class Chefe {
    private Chefe() {}
    static final int VIDAS = 3;
    private static final int FOLEGO = 120;
    /** Personagem -> as teclas que não param: no Fim, as de fuga e defesa (Shift+Z engole os tiros, Shift+C é o passo); nos outros, o Z. */
    private static final Map<String, Set<Integer>> MESMO_PRESO = Map.of("fim", Set.of(PowerData.SLOT_SHIFT, PowerData.SLOT_SHIFT + 2));
    private static final double EMPURRA = .5;
    private static final ResourceLocation VIDA = ResourceLocation.fromNamespaceAndPath(SoulsEnd.ID, "chefe");

    private static final class Dados { int vidas; long firme, cena; }
    private static final Map<UUID, Dados> CHEFES = new HashMap<>();

    static void registra() {
        Stun.firm = Chefe::aguenta;
        PowerLogic.evenStunned = Chefe::reage;
        Combat.weight = e -> de(e) == null ? 1 : EMPURRA;
    }
    private static Dados de(Entity e) { return CHEFES.isEmpty() || !Personagens.gente(e) ? null : CHEFES.get(e.getUUID()); }
    /** Quantas vidas ele vale: o que tira uma parte da vida toda é dividido por isso. */
    static int vidas(LivingEntity e) { Dados d = de(e); return d == null ? 1 : d.vidas; }

    private static boolean aguenta(LivingEntity e, int ticks, boolean inteiro) {
        Dados d = de(e);
        if (d == null) return false;
        long agora = e.level().getGameTime();
        if (inteiro) {
            d.cena = Math.max(d.cena, agora + ticks);
            return false;
        }
        if (ticks < Stun.INTERRUPT_TICKS || agora < d.firme) return true;
        d.firme = agora + ticks + FOLEGO;
        return false;
    }
    private static boolean reage(LivingEntity e, int tecla) {
        Dados d = de(e);
        return d != null && MESMO_PRESO.getOrDefault(Mini.sem(e.getData(ModAttachments.POWER).power), Set.of(0)).contains(tecla) && e.level().getGameTime() >= d.cena;
    }

    /** vidas 0 = desliga. */
    static void liga(LivingEntity p, int vidas) {
        if (vidas <= 0) CHEFES.remove(p.getUUID());
        else {
            Dados d = new Dados();
            d.vidas = vidas;
            CHEFES.put(p.getUUID(), d);
        }
        veste(p);
        p.setHealth(p.getMaxHealth());
        if (p instanceof ServerPlayer) p.getServer().getPlayerList().broadcastSystemMessage(Component.translatable("soulsend.chefe." + (vidas > 0 ? "ligou" : "desligou"), p.getDisplayName(), vidas).withStyle(ChatFormatting.GOLD), false);
    }
    private static void veste(LivingEntity p) {
        var a = p.getAttribute(Attributes.MAX_HEALTH);
        double quer = vidas(p) - 1, tem = a.getModifier(VIDA) instanceof AttributeModifier m ? m.amount() : 0;
        if (quer == tem) return;
        float parte = p.getHealth() / p.getMaxHealth();
        a.removeModifier(VIDA);
        if (quer > 0) a.addTransientModifier(new AttributeModifier(VIDA, quer, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        p.setHealth(parte * p.getMaxHealth());
    }
    /** Quem morreu ou caiu do jogo volta com outro corpo, sem a vida a mais. */
    static void tick(MinecraftServer s) {
        for (UUID id : CHEFES.keySet()) if (s.getPlayerList().getPlayer(id) instanceof ServerPlayer p && p.isAlive()) veste(p);
    }
    static void esquece(LivingEntity e) { CHEFES.remove(e.getUUID()); }
    static void limpa() { CHEFES.clear(); }
}
