package com.starkinhon.poderes.power;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

// Every power the mod has, by id. Empty for now: this is where the original powers go in, one register() each.
public final class Powers {
    private static final Map<String, Power> ALL = new LinkedHashMap<>();

    private Powers() {
    }

    public static Power register(Power power) {
        ALL.put(power.id(), power);
        return power;
    }

    // The power with this id, or null ("" = no power, only the base fighting).
    public static Power get(String id) {
        return id == null || id.isEmpty() ? null : ALL.get(id);
    }

    public static Collection<Power> all() {
        return Collections.unmodifiableCollection(ALL.values());
    }
}
