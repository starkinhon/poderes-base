package com.starkinhon.poderes.network;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.starkinhon.poderes.PoderesMod;
import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.client.ClientHooks;
import com.starkinhon.poderes.combat.CombatMode;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.combat.Melee;
import com.starkinhon.poderes.combat.Tasks;
import com.starkinhon.poderes.movement.Movement;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class ModPayloads {

    private ModPayloads() {
    }

    private static final StreamCodec<ByteBuf, Vec3> VEC3 = StreamCodec.composite(
            ByteBufCodecs.DOUBLE, Vec3::x,
            ByteBufCodecs.DOUBLE, Vec3::y,
            ByteBufCodecs.DOUBLE, Vec3::z,
            Vec3::new);

    private static <T extends CustomPacketPayload> CustomPacketPayload.Type<T> payloadType(String name) {
        return new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(PoderesMod.MODID, name));
    }

    // Client -> server: the player pressed an ability key.
    public record UseAbility(int slot) implements CustomPacketPayload {
        public static final Type<UseAbility> TYPE = payloadType("use_ability");
        public static final StreamCodec<ByteBuf, UseAbility> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, UseAbility::slot, UseAbility::new);

        @Override
        public Type<UseAbility> type() {
            return TYPE;
        }
    }

    // Server -> client: a scene (teatro) starts, age ticks ago.
    public record CenaComeca(com.starkinhon.poderes.teatro.jogo.Cena cena, int idade) implements CustomPacketPayload {
        public static final Type<CenaComeca> TYPE = payloadType("cena_comeca");
        public static final StreamCodec<net.minecraft.network.FriendlyByteBuf, CenaComeca> STREAM_CODEC = StreamCodec.of(
                (b, p) -> {
                    p.cena.escreve(b);
                    b.writeVarInt(p.idade);
                },
                b -> new CenaComeca(com.starkinhon.poderes.teatro.jogo.Cena.le(b), b.readVarInt()));

        @Override
        public Type<CenaComeca> type() {
            return TYPE;
        }
    }

    // Server -> client: a scene was cut short at second t of it.
    public record CenaCorta(int id, float t) implements CustomPacketPayload {
        public static final Type<CenaCorta> TYPE = payloadType("cena_corta");
        public static final StreamCodec<ByteBuf, CenaCorta> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, CenaCorta::id, ByteBufCodecs.FLOAT, CenaCorta::t, CenaCorta::new);

        @Override
        public Type<CenaCorta> type() {
            return TYPE;
        }
    }

    // Server -> client: numbers of a running scene changed (a hit on a barrier, a press in a duel).
    public record CenaMuda(int id, java.util.Map<String, Double> pares) implements CustomPacketPayload {
        public static final Type<CenaMuda> TYPE = payloadType("cena_muda");
        public static final StreamCodec<ByteBuf, CenaMuda> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, CenaMuda::id,
                ByteBufCodecs.map(java.util.HashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.DOUBLE), CenaMuda::pares, CenaMuda::new);

        @Override
        public Type<CenaMuda> type() {
            return TYPE;
        }
    }

    // Client -> server: the player started a standard move (Movement.Kind index) with this move input.
    public record UseMovement(int kind, float forward, float strafe) implements CustomPacketPayload {
        public static final Type<UseMovement> TYPE = payloadType("use_movement");
        public static final StreamCodec<ByteBuf, UseMovement> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, UseMovement::kind,
                ByteBufCodecs.FLOAT, UseMovement::forward,
                ByteBufCodecs.FLOAT, UseMovement::strafe,
                UseMovement::new);

        @Override
        public Type<UseMovement> type() {
            return TYPE;
        }
    }

    // Client -> server: the charged super jump (movement/SuperJump). on: the charge started (true) or was dropped
    // without a jump (false).
    public record SuperJumpCharge(boolean on) implements CustomPacketPayload {
        public static final Type<SuperJumpCharge> TYPE = payloadType("super_jump_charge");
        public static final StreamCodec<ByteBuf, SuperJumpCharge> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.BOOL, SuperJumpCharge::on, SuperJumpCharge::new);

        @Override
        public Type<SuperJumpCharge> type() {
            return TYPE;
        }
    }

    // Client -> server: the super jump went after this many ticks of charge (the client already launched itself).
    public record SuperJumpLaunch(int ticks) implements CustomPacketPayload {
        public static final Type<SuperJumpLaunch> TYPE = payloadType("super_jump_launch");
        public static final StreamCodec<ByteBuf, SuperJumpLaunch> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, SuperJumpLaunch::ticks, SuperJumpLaunch::new);

        @Override
        public Type<SuperJumpLaunch> type() {
            return TYPE;
        }
    }

    // Client -> server: the next punch of the combo, even into the air. key: the "Ataque rápido" of the base attack
    // selector (works with anything in hand and starts combat mode); otherwise a left click with an empty hand in combat.
    public record Punch(boolean key) implements CustomPacketPayload {
        public static final Type<Punch> TYPE = payloadType("punch");
        public static final StreamCodec<ByteBuf, Punch> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.BOOL, Punch::key, Punch::new);

        @Override
        public Type<Punch> type() {
            return TYPE;
        }
    }

    // Client -> server: the defense key went down or up.
    public record Guard(boolean down) implements CustomPacketPayload {
        public static final Type<Guard> TYPE = payloadType("guard");
        public static final StreamCodec<ByteBuf, Guard> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.BOOL, Guard::down, Guard::new);

        @Override
        public Type<Guard> type() {
            return TYPE;
        }
    }

    // Client -> server: the key that uses the picked base attack went down or up (a held Forte charges, a held
    // Barragem lasts longer).
    public record AttackHold(boolean down) implements CustomPacketPayload {
        public static final Type<AttackHold> TYPE = payloadType("attack_hold");
        public static final StreamCodec<ByteBuf, AttackHold> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.BOOL, AttackHold::down, AttackHold::new);

        @Override
        public Type<AttackHold> type() {
            return TYPE;
        }
    }

    // Client -> server: a skill key went down or up (the giant Katon is thrown when it comes up).
    public record AbilityHold(boolean down) implements CustomPacketPayload {
        public static final Type<AbilityHold> TYPE = payloadType("ability_hold");
        public static final StreamCodec<ByteBuf, AbilityHold> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.BOOL, AbilityHold::down, AbilityHold::new);

        @Override
        public Type<AbilityHold> type() {
            return TYPE;
        }
    }

    // Client -> server: double tap of the sprint key (Ctrl): appear in front of whoever the player fights or aims at.
    public record Teleport() implements CustomPacketPayload {
        public static final Type<Teleport> TYPE = payloadType("teleport");
        public static final StreamCodec<ByteBuf, Teleport> STREAM_CODEC = StreamCodec.unit(new Teleport());

        @Override
        public Type<Teleport> type() {
            return TYPE;
        }
    }

    // Server -> client: entityId is guarding (arms up) or stopped.
    public record GuardPose(int entityId, boolean on) implements CustomPacketPayload {
        public static final Type<GuardPose> TYPE = payloadType("guard_pose");
        public static final StreamCodec<ByteBuf, GuardPose> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, GuardPose::entityId,
                ByteBufCodecs.BOOL, GuardPose::on,
                GuardPose::new);

        @Override
        public Type<GuardPose> type() {
            return TYPE;
        }
    }

    // Server -> client: entityId's guard blocked (0), parried (1) or broke (2), for the guard's reaction pose.
    public record GuardHit(int entityId, int kind) implements CustomPacketPayload {
        public static final Type<GuardHit> TYPE = payloadType("guard_hit");
        public static final StreamCodec<ByteBuf, GuardHit> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, GuardHit::entityId,
                ByteBufCodecs.VAR_INT, GuardHit::kind,
                GuardHit::new);

        @Override
        public Type<GuardHit> type() {
            return TYPE;
        }
    }

    // Server -> client: the player's own guard meter (combat/Defense), 0..1, or -1 while the guard is broken
    // (client/GuardBar).
    public record GuardMeter(float value) implements CustomPacketPayload {
        public static final Type<GuardMeter> TYPE = payloadType("guard_meter");
        public static final StreamCodec<ByteBuf, GuardMeter> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.FLOAT, GuardMeter::value,
                GuardMeter::new);

        @Override
        public Type<GuardMeter> type() {
            return TYPE;
        }
    }

    // Server -> client: power state for the HUD.
    public record SyncPower(String power, float ult, List<Integer> cooldowns, boolean combat, int tier) implements CustomPacketPayload {
        public static final Type<SyncPower> TYPE = payloadType("sync_power");
        public static final StreamCodec<ByteBuf, SyncPower> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.STRING_UTF8, SyncPower::power,
                ByteBufCodecs.FLOAT, SyncPower::ult,
                ByteBufCodecs.VAR_INT.apply(ByteBufCodecs.list()), SyncPower::cooldowns,
                ByteBufCodecs.BOOL, SyncPower::combat,
                ByteBufCodecs.VAR_INT, SyncPower::tier,
                SyncPower::new);

        public static SyncPower of(PowerData data) {
            List<Integer> cooldowns = new ArrayList<>();
            for (int cooldown : data.cooldowns) {
                cooldowns.add(cooldown);
            }
            return new SyncPower(data.power, data.ult, cooldowns, data.combat, data.tier);
        }

        void applyTo(Player player) {
            PowerData data = player.getData(ModAttachments.POWER);
            data.power = power;
            data.ult = ult;
            data.combat = combat;
            data.tier = tier;
            for (int i = 0; i < data.cooldowns.length && i < cooldowns.size(); i++) {
                data.cooldowns[i] = cooldowns.get(i);
            }
        }

        @Override
        public Type<SyncPower> type() {
            return TYPE;
        }
    }

    // Server -> client: the player's attack stamina, its max and the exhaustion ticks left (combat/Stamina).
    public record SyncStamina(float stamina, float max, int exhaustedTicks) implements CustomPacketPayload {
        public static final Type<SyncStamina> TYPE = payloadType("sync_stamina");
        public static final StreamCodec<ByteBuf, SyncStamina> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.FLOAT, SyncStamina::stamina,
                ByteBufCodecs.FLOAT, SyncStamina::max,
                ByteBufCodecs.VAR_INT, SyncStamina::exhaustedTicks,
                SyncStamina::new);

        void applyTo(Player player) {
            PowerData data = player.getData(ModAttachments.POWER);
            data.stamina = stamina;
            data.staminaMax = max;
            data.exhaustedTicks = exhaustedTicks;
        }

        @Override
        public Type<SyncStamina> type() {
            return TYPE;
        }
    }

    // Server -> client: how far the attack the player holds has charged, 0..1, or -1 when nothing charges (combat/Charge).
    public record SyncCharge(float progress) implements CustomPacketPayload {
        public static final Type<SyncCharge> TYPE = payloadType("sync_charge");
        public static final StreamCodec<ByteBuf, SyncCharge> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.FLOAT, SyncCharge::progress, SyncCharge::new);

        void applyTo(Player player) {
            player.getData(ModAttachments.POWER).chargeSent = progress;
        }

        @Override
        public Type<SyncCharge> type() {
            return TYPE;
        }
    }

    // Server -> client: a player started a skill with a body animation (timing comes from the skill's spec).
    public record PlaySkillAnimation(int entityId, String skill, boolean awakened) implements CustomPacketPayload {
        public static final Type<PlaySkillAnimation> TYPE = payloadType("play_skill_animation");
        // Sent as the skill when a held skill is let go: an animation waiting at its "soltar" mark plays the rest (the
        // throw); anything else just stops, like "".
        public static final String RELEASE = ">";
        // Before the name of an animation (">goku.kame", "<goku.kame"), only that one hears it, so a move that ends late
        // never lets go of the pose of whatever came after it. STOP: cut off, it blends out from where it is; it takes
        // every animation whose name starts like that.
        public static final String STOP = "<";
        public static final StreamCodec<ByteBuf, PlaySkillAnimation> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, PlaySkillAnimation::entityId,
                ByteBufCodecs.STRING_UTF8, PlaySkillAnimation::skill,
                ByteBufCodecs.BOOL, PlaySkillAnimation::awakened,
                PlaySkillAnimation::new);

        @Override
        public Type<PlaySkillAnimation> type() {
            return TYPE;
        }
    }

    // Server -> client: entityId threw hit number step of the punch combo (its pose is in padrao.combo.json).
    public record ComboAnimation(int entityId, int step) implements CustomPacketPayload {
        public static final Type<ComboAnimation> TYPE = payloadType("combo_animation");
        public static final StreamCodec<ByteBuf, ComboAnimation> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, ComboAnimation::entityId,
                ByteBufCodecs.VAR_INT, ComboAnimation::step,
                ComboAnimation::new);

        @Override
        public Type<ComboAnimation> type() {
            return TYPE;
        }
    }

    // Server -> client: entityId's punch connected; its animation stands still for ticks (hitstop).
    public record Hitstop(int entityId, int ticks) implements CustomPacketPayload {
        public static final Type<Hitstop> TYPE = payloadType("hitstop");
        public static final StreamCodec<ByteBuf, Hitstop> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, Hitstop::entityId,
                ByteBufCodecs.VAR_INT, Hitstop::ticks,
                Hitstop::new);

        @Override
        public Type<Hitstop> type() {
            return TYPE;
        }
    }

    // Server -> client: shake this player's camera (big impacts).
    public record ScreenShake(float strength, int ticks) implements CustomPacketPayload {
        public static final Type<ScreenShake> TYPE = payloadType("screen_shake");
        public static final StreamCodec<ByteBuf, ScreenShake> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.FLOAT, ScreenShake::strength,
                ByteBufCodecs.VAR_INT, ScreenShake::ticks,
                ScreenShake::new);

        @Override
        public Type<ScreenShake> type() {
            return TYPE;
        }
    }

    // Server -> client: moment momento of a skill happened at pos facing dir; the client plays the matching entries
    // of the skill's "vfx" list (client/fx/SkillEffects). entityId (-1 for none) is who the effects can follow, and
    // ticks how long this moment lasts (0 when it has no length).
    // owner (-1 for none) is whose move it belongs to: when that move is cut off (SkillStop) the client takes its effects away.
    public record PlayEffects(String skill, boolean awakened, String momento, Vec3 pos, Vec3 dir, int entityId, int ticks, int owner)
            implements CustomPacketPayload {
        public static final Type<PlayEffects> TYPE = payloadType("play_effects");
        public static final StreamCodec<ByteBuf, PlayEffects> STREAM_CODEC = StreamCodec.of((buf, p) -> {
            ByteBufCodecs.STRING_UTF8.encode(buf, p.skill());
            ByteBufCodecs.BOOL.encode(buf, p.awakened());
            ByteBufCodecs.STRING_UTF8.encode(buf, p.momento());
            VEC3.encode(buf, p.pos());
            VEC3.encode(buf, p.dir());
            ByteBufCodecs.VAR_INT.encode(buf, p.entityId());
            ByteBufCodecs.VAR_INT.encode(buf, p.ticks());
            ByteBufCodecs.VAR_INT.encode(buf, p.owner());
        }, buf -> new PlayEffects(ByteBufCodecs.STRING_UTF8.decode(buf), ByteBufCodecs.BOOL.decode(buf), ByteBufCodecs.STRING_UTF8.decode(buf),
                VEC3.decode(buf), VEC3.decode(buf), ByteBufCodecs.VAR_INT.decode(buf), ByteBufCodecs.VAR_INT.decode(buf),
                ByteBufCodecs.VAR_INT.decode(buf)));

        @Override
        public Type<PlayEffects> type() {
            return TYPE;
        }
    }

    // Server -> client: a sound of owner's move (combat/SkillStop). Played by the client itself so it can be cut off the
    // moment the move is (StopOwnerFx). screen: only for this player's ears, at their own position (no distance).
    public record OwnedSound(int owner, ResourceLocation sound, Vec3 pos, float volume, float pitch, boolean screen, long seed)
            implements CustomPacketPayload {
        public static final Type<OwnedSound> TYPE = payloadType("owned_sound");
        public static final StreamCodec<ByteBuf, OwnedSound> STREAM_CODEC = StreamCodec.of((buf, p) -> {
            ByteBufCodecs.VAR_INT.encode(buf, p.owner());
            ResourceLocation.STREAM_CODEC.encode(buf, p.sound());
            VEC3.encode(buf, p.pos());
            ByteBufCodecs.FLOAT.encode(buf, p.volume());
            ByteBufCodecs.FLOAT.encode(buf, p.pitch());
            ByteBufCodecs.BOOL.encode(buf, p.screen());
            ByteBufCodecs.VAR_LONG.encode(buf, p.seed());
        }, buf -> new OwnedSound(ByteBufCodecs.VAR_INT.decode(buf), ResourceLocation.STREAM_CODEC.decode(buf), VEC3.decode(buf),
                ByteBufCodecs.FLOAT.decode(buf), ByteBufCodecs.FLOAT.decode(buf), ByteBufCodecs.BOOL.decode(buf), ByteBufCodecs.VAR_LONG.decode(buf)));

        @Override
        public Type<OwnedSound> type() {
            return TYPE;
        }
    }

    // Server -> client: owner's move was cut off (stunned, sealed, died, the Domain shattered): its sounds stop now and its
    // effects (the skill file's vfx, held orbs) fade out at once.
    public record StopOwnerFx(int owner) implements CustomPacketPayload {
        public static final Type<StopOwnerFx> TYPE = payloadType("stop_owner_fx");
        public static final StreamCodec<ByteBuf, StopOwnerFx> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, StopOwnerFx::owner,
                StopOwnerFx::new);

        @Override
        public Type<StopOwnerFx> type() {
            return TYPE;
        }
    }

    // Server -> client: an attack in flight was erased (Bills' hakaizinho): stop drawing what skill had around pos.
    public record EraseAttack(String skill, Vec3 pos, float radius) implements CustomPacketPayload {
        public static final Type<EraseAttack> TYPE = payloadType("erase_attack");
        public static final StreamCodec<ByteBuf, EraseAttack> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.STRING_UTF8, EraseAttack::skill,
                VEC3, EraseAttack::pos,
                ByteBufCodecs.FLOAT, EraseAttack::radius,
                EraseAttack::new);

        @Override
        public Type<EraseAttack> type() {
            return TYPE;
        }
    }

    // Server -> client: the look of a hand-to-hand move (combat/PunchFx; kinds there, sent as kind | rgb << 4), drawn by
    // client/fx/PunchFxRenderer. entityId: who it follows (-1: stays at pos).
    public record PunchFx(int kind, int entityId, Vec3 pos, Vec3 dir, float a, float b) implements CustomPacketPayload {
        public static final Type<PunchFx> TYPE = payloadType("punch_fx");
        public static final StreamCodec<ByteBuf, PunchFx> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, PunchFx::kind,
                ByteBufCodecs.VAR_INT, PunchFx::entityId,
                VEC3, PunchFx::pos,
                VEC3, PunchFx::dir,
                ByteBufCodecs.FLOAT, PunchFx::a,
                ByteBufCodecs.FLOAT, PunchFx::b,
                PunchFx::new);

        @Override
        public Type<PunchFx> type() {
            return TYPE;
        }
    }

    public record ToggleCombat() implements CustomPacketPayload {
        public static final Type<ToggleCombat> TYPE = payloadType("toggle_combat");
        public static final StreamCodec<ByteBuf, ToggleCombat> STREAM_CODEC = StreamCodec.unit(new ToggleCombat());

        @Override
        public Type<ToggleCombat> type() {
            return TYPE;
        }
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(UseAbility.TYPE, UseAbility.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                Tasks.as(player, () -> {
                    if (!com.starkinhon.poderes.teatro.jogo.Atos.tecla(player, payload.slot())) {
                        PowerLogic.tryUse(player, payload.slot());
                    }
                });
            }
        }));
        registrar.playToServer(UseMovement.TYPE, UseMovement.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                Tasks.as(player, () -> Movement.onPlayerMove(player, payload.kind(), payload.forward(), payload.strafe()));
            }
        }));
        registrar.playToServer(SuperJumpCharge.TYPE, SuperJumpCharge.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                com.starkinhon.poderes.movement.SuperJump.onCharge(player, payload.on());
            }
        }));
        registrar.playToServer(SuperJumpLaunch.TYPE, SuperJumpLaunch.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                com.starkinhon.poderes.movement.SuperJump.onLaunch(player, payload.ticks());
            }
        }));
        registrar.playToServer(Punch.TYPE, Punch.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player) || !CombatMode.fighter(player) || player.isSpectator()) {
                return;
            }
            if (payload.key()) {
                CombatMode.enter(player);
                Tasks.as(player, () -> Melee.punch(player, null));
            } else if (CombatMode.freeHand(player) && CombatMode.in(player)) {
                Tasks.as(player, () -> Melee.punch(player, null));
            }
        }));
        registrar.playToServer(Guard.TYPE, Guard.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                Tasks.as(player, () -> Defense.setGuard(player, payload.down()));
            }
        }));
        registrar.playToServer(AttackHold.TYPE, AttackHold.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                player.getData(ModAttachments.POWER).attackHeld = payload.down();
            }
        }));
        registrar.playToServer(AbilityHold.TYPE, AbilityHold.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                player.getData(ModAttachments.POWER).abilityHeld = payload.down();
            }
        }));
        registrar.playToServer(Teleport.TYPE, Teleport.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                Tasks.as(player, () -> Movement.teleport(player));
            }
        }));
        registrar.playToClient(CenaComeca.TYPE, CenaComeca.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.cenaComeca(payload.cena(), payload.idade())));
        registrar.playToClient(CenaCorta.TYPE, CenaCorta.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.cenaCorta(payload.id(), payload.t())));
        registrar.playToClient(CenaMuda.TYPE, CenaMuda.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.cenaMuda(payload.id(), payload.pares())));
        registrar.playToClient(SyncPower.TYPE, SyncPower.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> payload.applyTo(context.player())));
        registrar.playToClient(SyncStamina.TYPE, SyncStamina.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> payload.applyTo(context.player())));
        registrar.playToClient(SyncCharge.TYPE, SyncCharge.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> payload.applyTo(context.player())));
        registrar.playToClient(PlaySkillAnimation.TYPE, PlaySkillAnimation.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.playSkillAnimation(payload.entityId(), payload.skill(), payload.awakened())));
        registrar.playToClient(ComboAnimation.TYPE, ComboAnimation.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.comboAnimation(payload.entityId(), payload.step())));
        registrar.playToClient(GuardPose.TYPE, GuardPose.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.guardPose(payload.entityId(), payload.on())));
        registrar.playToClient(GuardHit.TYPE, GuardHit.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.guardHit(payload.entityId(), payload.kind())));
        registrar.playToClient(GuardMeter.TYPE, GuardMeter.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.guardMeter(payload.value())));
        registrar.playToClient(Hitstop.TYPE, Hitstop.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.hitstop(payload.entityId(), payload.ticks())));
        registrar.playToClient(ScreenShake.TYPE, ScreenShake.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.screenShake(payload.strength(), payload.ticks())));
        registrar.playToClient(PlayEffects.TYPE, PlayEffects.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.playEffects(payload.skill(), payload.awakened(), payload.momento(), payload.pos(), payload.dir(),
                        payload.entityId(), payload.ticks(), payload.owner())));
        registrar.playToClient(OwnedSound.TYPE, OwnedSound.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.ownedSound(payload.owner(), payload.sound(), payload.pos(), payload.volume(), payload.pitch(), payload.screen(),
                        payload.seed())));
        registrar.playToClient(StopOwnerFx.TYPE, StopOwnerFx.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.stopOwnerFx(payload.owner())));
        registrar.playToClient(EraseAttack.TYPE, EraseAttack.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.eraseAttack(payload.skill(), payload.pos(), payload.radius())));
        registrar.playToClient(PunchFx.TYPE, PunchFx.STREAM_CODEC, (payload, context) -> context.enqueueWork(
                () -> ClientHooks.punchFx(payload.kind(), payload.entityId(), payload.pos(), payload.dir(), payload.a(), payload.b())));
        registrar.playToServer(ToggleCombat.TYPE, ToggleCombat.STREAM_CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                Tasks.as(player, () -> CombatMode.toggle(player));
            }
        }));
    }
}
