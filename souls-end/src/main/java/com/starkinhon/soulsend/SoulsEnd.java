package com.starkinhon.soulsend;

import java.io.IOException;
import java.io.InputStream;

import com.starkinhon.poderes.teatro.Tc;
import com.starkinhon.poderes.teatro.jogo.Elenco;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.power.Powers;

import net.minecraft.server.level.ServerPlayer;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.PlayLevelSoundEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/** Souls: End. Os golpes de cada personagem vêm das prévias aprovadas, traduzidos (pacote gerado); aqui ficam as regras deles. */
@Mod(SoulsEnd.ID)
public final class SoulsEnd {
    public static final String ID = "soulsend";

    private static final DeferredRegister<EntityType<?>> BICHOS = DeferredRegister.create(Registries.ENTITY_TYPE, ID);
    static final Supplier<EntityType<Clone>> CLONE = BICHOS.register("clone", () -> EntityType.Builder.<Clone>of(Clone::new, MobCategory.MISC).sized(.6f, 1.8f).eyeHeight(1.62f).clientTrackingRange(10).updateInterval(1).noSave().noSummon().build("clone"));

    static final Supplier<EntityType<Corpo>> CORPO = BICHOS.register("corpo", () -> EntityType.Builder.<Corpo>of(Corpo::new, MobCategory.MISC).sized(.6f, .3f).clientTrackingRange(10).updateInterval(4).fireImmune().noSave().noSummon().build("corpo"));

    /** Os seis lutando sozinhos, cada um com o ovo dele. */
    static final Map<String, Supplier<EntityType<Lutador>>> LUTADORES = new LinkedHashMap<>();
    private static final DeferredRegister.Items OVOS = DeferredRegister.createItems(ID);
    private static void lutador(String id, int cor, int pinta) {
        DeferredHolder<EntityType<?>, EntityType<Lutador>> t = BICHOS.register(id, () -> EntityType.Builder.<Lutador>of((q, l) -> new Lutador(q, l, id), MobCategory.MISC).sized(.6f, 1.8f).eyeHeight(1.62f).clientTrackingRange(10).updateInterval(1).build(id));
        LUTADORES.put(id, t);
        OVOS.register("ovo_" + id, () -> new DeferredSpawnEggItem(t, cor, pinta, new Item.Properties()));
    }
    static {
        lutador("fim", 0x101611, 0x5CFF60);
        lutador("clarao", 0xF2F6FF, 0x6FC3FF);
        lutador("vanguarda", 0x2C3A52, 0xC9D6E6);
        lutador("mestre", 0x3F6BFF, 0xE8ECF5);
        lutador("trapaceiro", 0x2F8F5B, 0xE2C15A);
        lutador("dama", 0xDFF4FF, 0x8FD8FF);
    }

    public SoulsEnd(IEventBus bus) {
        BICHOS.register(bus);
        bus.addListener((EntityAttributeCreationEvent e) -> {
            e.put(CLONE.get(), Clone.atributos().build());
            for (var l : LUTADORES.values()) e.put(l.get(), Lutador.atributos().build());
        });
        OVOS.register(bus);
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> { if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) for (var o : OVOS.getEntries()) e.accept(o.get()); });
        Tc.leitor = SoulsEnd::runa;
        Elenco.registra(ID, "cla", () -> { var t = new com.starkinhon.soulsend.gerado.cla.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "van", () -> { var t = new com.starkinhon.soulsend.gerado.van.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "mes", () -> { var t = new com.starkinhon.soulsend.gerado.mes.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "tra", () -> { var t = new com.starkinhon.soulsend.gerado.tra.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "dama", () -> { var t = new com.starkinhon.soulsend.gerado.dama.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "fim", () -> { var t = new com.starkinhon.soulsend.gerado.fim.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        // as mesmas técnicas na mão do Fim, nas cores dele
        Elenco.registra(ID, "rcla", "cla", () -> { var t = new com.starkinhon.soulsend.gerado.rcla.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "rvan", "van", () -> { var t = new com.starkinhon.soulsend.gerado.rvan.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "rmes", "mes", () -> { var t = new com.starkinhon.soulsend.gerado.rmes.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "rtra", "tra", () -> { var t = new com.starkinhon.soulsend.gerado.rtra.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "rdama", "dama", () -> { var t = new com.starkinhon.soulsend.gerado.rdama.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        com.starkinhon.poderes.teatro.jogo.Atos.cara = (c, q) -> !q.equals("fim") && Estoque.ehFim(c.getData(com.starkinhon.poderes.ModAttachments.POWER).power) ? "r" + q : q;
        com.starkinhon.poderes.power.PowerLogic.before = (p, tecla) -> Estoque.travado(p, tecla) || Casca.tecla(p, tecla) || Mini.antes(p, tecla) || Arma.falta(p, tecla);
        Powers.register(Clarao.poder());
        Powers.register(Vanguarda.poder());
        Powers.register(Mestre.poder());
        Powers.register(Trapaceiro.poder());
        Powers.register(Dama.poder());
        Powers.register(Fim.poder());
        Estoque.registra();
        Combat.mates = (a, b) -> Grupo.juntos(a, b) || Time.juntos(a, b);
        Chefe.registra();
        Dupla.junto();
        bus.addListener(Recados::registra);
        var jogo = NeoForge.EVENT_BUS;
        Arma.registra(bus, jogo);
        Mini.registra(bus, jogo);
        jogo.addListener(Comandos::registra);
        jogo.addListener(net.neoforged.bus.api.EventPriority.HIGHEST, Regras::dano);
        jogo.addListener((ServerTickEvent.Post e) -> {
            Grupo.tick(e.getServer());
            Chefe.tick(e.getServer());
            Personagens.tick(e.getServer());
            Recusa.tick(e.getServer());
            Estoque.tick(e.getServer());
            Time.tick(e.getServer());
            Arma.tick(e.getServer());
            Mini.tick(e.getServer());
        });
        jogo.addListener((ServerStoppedEvent e) -> {
            Grupo.limpa();
            Chefe.limpa();
            Time.limpa();
            Personagens.limpa();
            Regras.limpa();
            Estoque.limpa();
            Arma.limpa();
            Mini.limpa();
            Trapaceiro.esquece();
        });
        jogo.addListener((PlayerEvent.PlayerLoggedInEvent e) -> { if (e.getEntity() instanceof ServerPlayer p) { Grupo.voltou(p); Fim.devolve(p); Personagens.entrou(p); Estoque.entrou(p); } });
        jogo.addListener((PlayerEvent.PlayerLoggedOutEvent e) -> { if (e.getEntity() instanceof ServerPlayer p) { Grupo.caiu(p); Personagens.saiu(p); Arma.saiu(p); Recusa.saiu(p); } });
        jogo.addListener((PlayerTickEvent.Post e) -> { if (e.getEntity() instanceof ServerPlayer p) Trapaceiro.anota(p); });
        // quem está oculto não faz barulho nem é achado pelos bichos
        jogo.addListener((PlayLevelSoundEvent.AtEntity e) -> { if (e.getEntity() instanceof LivingEntity v && Ocultos.esta(v)) e.setCanceled(true); });
        jogo.addListener((LivingChangeTargetEvent e) -> { if (e.getNewAboutToBeSetTarget() != null && Ocultos.esta(e.getNewAboutToBeSetTarget())) e.setCanceled(true); });
        jogo.addListener(Lutador::bateu);
        jogo.addListener(net.neoforged.bus.api.EventPriority.LOWEST, Lutador::caiu);
        jogo.addListener(net.neoforged.bus.api.EventPriority.HIGHEST, Recusa::morre);
        jogo.addListener(net.neoforged.bus.api.EventPriority.LOWEST, Corpo::morreu);
        jogo.addListener((LivingDeathEvent e) -> { if (Personagens.gente(e.getEntity())) { Regras.morreu(e.getEntity()); Estoque.morreu(e.getEntity()); }
            if (e.getEntity() instanceof ServerPlayer p) Arma.morreu(p);
        });
    }

    public static Collection<Supplier<EntityType<Lutador>>> tiposLutador() { return LUTADORES.values(); }
    public static EntityType<Clone> tipoClone() { return CLONE.get(); }
    public static EntityType<Corpo> tipoCorpo() { return CORPO.get(); }

    /** As runas do Fim já pintadas (assets/soulsend/arte). */
    private static byte[] runa(String nome) {
        try (InputStream f = SoulsEnd.class.getResourceAsStream("/assets/" + ID + "/arte/" + nome + ".bin")) {
            return f == null ? null : f.readAllBytes();
        } catch (IOException e) {
            return null;
        }
    }
}
