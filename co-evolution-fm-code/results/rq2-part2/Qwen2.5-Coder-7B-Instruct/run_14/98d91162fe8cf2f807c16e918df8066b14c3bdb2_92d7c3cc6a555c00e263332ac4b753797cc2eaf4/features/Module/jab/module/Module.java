package jab.module;

import java.util.Map;

public class Module {
    protected Map<String, BotInfo> botsInfo;
    protected BotInfo enemy;

    public Module() {
        botsInfo = Map.of();
    }

    public void execute() {
        // Execute bot logic
    }
}