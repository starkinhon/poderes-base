package com.starkinhon.poderes.skill;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkinhon.poderes.PoderesMod;

// Loads skill specs bundled in the mod jar or in an addon's. Both sides read the same file, so the client knows the animation timing.
// A skill can have a "despertado" block with only the values that change in awakened mode; it is laid over the rest.
public final class SkillSpecs {
    private static final Gson GSON = new Gson();
    private static final Map<String, Object> CACHE = new ConcurrentHashMap<>();
    // the files as they are, read ahead of time (warm)
    private static final Map<String, JsonObject> RAW = new ConcurrentHashMap<>();

    private SkillSpecs() {
    }

    // The key includes the type: in singleplayer the server and the client share this cache and read
    // the same file as different records (e.g. MangekyoSpec on the server, CutsceneSpec.Holder on the client).
    // (no lock: one thread reading a file must not hold the others, the HUD asks here every frame)
    public static <T> T get(String id, Class<T> type, boolean awakened) {
        String key = type.getName() + ":" + id + (awakened ? "#despertado" : "");
        Object have = CACHE.get(key);
        if (have == null) {
            T made = GSON.fromJson(json(id, awakened), type);
            Object first = CACHE.putIfAbsent(key, made);
            have = first == null ? made : first;
        }
        return type.cast(have);
    }

    // Reads every skill file, from a thread where the wait doesn't show.
    public static void warm() {
        Path dir = net.neoforged.fml.ModList.get().getModFileById(PoderesMod.MODID).getFile().findResource("data", PoderesMod.MODID, "souls_skills");
        List<Path> files;
        try (Stream<Path> all = Files.list(dir)) {
            files = all.toList();
        } catch (java.io.IOException e) {
            PoderesMod.LOGGER.warn("Could not list the skill files", e);
            return;
        }
        for (Path f : files) {
            String name = f.getFileName().toString();
            if (name.endsWith(".json")) {
                String id = name.substring(0, name.length() - ".json".length());
                RAW.putIfAbsent(id, load(id));
            }
        }
    }

    private static JsonObject json(String id, boolean awakened) {
        JsonObject json = read(id);
        JsonElement awakenedBlock = json.remove("despertado");
        if (awakened && awakenedBlock instanceof JsonObject overrides) {
            merge(json, overrides);
        }
        return json;
    }

    // Objects merge key by key; anything else (numbers, lists, text) replaces the base value.
    private static void merge(JsonObject base, JsonObject overrides) {
        for (Map.Entry<String, JsonElement> entry : overrides.entrySet()) {
            JsonElement current = base.get(entry.getKey());
            if (current instanceof JsonObject currentObject && entry.getValue() instanceof JsonObject overrideObject) {
                merge(currentObject, overrideObject);
            } else {
                base.add(entry.getKey(), entry.getValue().deepCopy());
            }
        }
    }

    // Whether the skill has a spec file (some poses are only keyframe animations, like gojo.dominio_relampago).
    public static boolean exists(String id) {
        return file(id) != null;
    }

    private static JsonObject read(String id) {
        JsonObject raw = RAW.get(id);
        return raw != null ? raw.deepCopy() : load(id);
    }

    private static JsonObject load(String id) {
        Path file = file(id);
        try {
            if (file == null) {
                throw new IllegalStateException("No data/" + PoderesMod.MODID + "/souls_skills/" + id + ".json in this mod or in any other");
            }
            return JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (Exception e) {
            PoderesMod.LOGGER.error("Could not load skill {}", id, e);
            throw new IllegalStateException("Could not load skill " + id, e);
        }
    }

    // data/poderes/souls_skills/<id>.json: this mod's own, else any addon's (same folder inside the addon's jar).
    private static Path file(String id) {
        Path own = in(net.neoforged.fml.ModList.get().getModFileById(PoderesMod.MODID), id);
        if (own != null) {
            return own;
        }
        for (var mod : net.neoforged.fml.ModList.get().getModFiles()) {
            Path found = in(mod, id);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    private static Path in(net.neoforged.neoforgespi.language.IModFileInfo mod, String id) {
        Path path = mod.getFile().findResource("data", PoderesMod.MODID, "souls_skills", id + ".json");
        return Files.exists(path) ? path : null;
    }
}
