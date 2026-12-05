package jab.module;

import java.util.Map;

public abstract class Module {
    protected Map<String, BotInfo> botsInfo;
    public BotInfo enemy;

    public Module() {
        // Constructor logic can be defined here
    }
}