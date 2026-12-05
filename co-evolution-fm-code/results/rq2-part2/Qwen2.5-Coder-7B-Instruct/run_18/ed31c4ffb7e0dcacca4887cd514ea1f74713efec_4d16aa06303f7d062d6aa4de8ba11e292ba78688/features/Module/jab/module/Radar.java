package jab.module;

import java.util.HashMap;
import java.util.Map;

public class Radar {
    public static final Map<String, Radar> radars = new HashMap<>();

    public static Radar getRadar(String name) {
        return radars.get(name);
    }

    public static void registerRadar(String name, Radar radar) {
        radars.put(name, radar);
    }

    public void activate() {
        // Default radar logic
    }
}