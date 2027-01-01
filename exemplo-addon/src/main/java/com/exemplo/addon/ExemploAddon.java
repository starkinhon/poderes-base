package com.exemplo.addon;

import java.util.List;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Fx;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.combat.Tasks;
import com.starkinhon.poderes.power.Ability;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.power.Powers;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.fml.common.Mod;

// Exemplo de addon: um poder com um golpe só, no Z. No jogo: /poderes escolher exemplo
@Mod("exemploaddon")
public class ExemploAddon {
    public ExemploAddon() {
        // id, cor, multiplicador do soco, golpes na ordem Z, X, C, V (ultimate) e B
        Powers.register(new Power("exemplo", 0x66CCFF, 1.0f, List.of(
                new Ability(60, 0, ExemploAddon::empurrao)))); // 60 ticks = 3 segundos de recarga
    }

    // Empurra quem está na frente, até 6 blocos. Devolver false = não há ninguém, e nada é gasto.
    private static boolean empurrao(LivingEntity caster, ServerLevel level) {
        if (Combat.inCone(caster, 6, 0.6).isEmpty()) {
            return false;
        }
        // Animação: assets/poderes/animations/exemplo.empurrao.json. O braço estica no tick 1.
        Fx.animation(caster, "exemplo.empurrao");
        // 8 ticks ocupado. Se quem usou for atordoado ou morrer antes, o golpe não sai.
        Tasks.move(caster, 8, idade -> {
            if (idade < 1) {
                return false; // ainda não é a hora: chama de novo no próximo tick
            }
            for (LivingEntity alvo : Combat.inCone(caster, 6, 0.6)) {
                Combat.hurt(caster, alvo, 40); // o tier de quem bate muda esse dano sozinho
                Combat.push(alvo, Combat.flatLook(caster), 1.5, 0.4);
                Stun.apply(alvo, 20);
                // Efeitos: os do momento "acerto" em data/poderes/souls_skills/exemplo.empurrao.json
                Fx.effects(level, "exemplo.empurrao", false, "acerto", Combat.center(alvo), Combat.flatLook(caster));
            }
            return true; // acabou
        });
        return true;
    }
}
