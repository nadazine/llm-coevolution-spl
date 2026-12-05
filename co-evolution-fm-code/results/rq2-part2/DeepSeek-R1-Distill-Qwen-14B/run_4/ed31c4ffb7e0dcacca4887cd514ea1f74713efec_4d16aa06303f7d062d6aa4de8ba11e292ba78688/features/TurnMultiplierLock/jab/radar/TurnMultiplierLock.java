package jab.radar;

import jab.module.Rader;
import jab.module.Module;

public class TurnMultiplierLock implements Radar {

    Module bot;

    public TurnMultiplierLock(Module bot) {
        this.bot = bot;
    }

    @Override
    public void scan(List<BotInfo> botsInfo) {
        // Implementation for TurnMultiplierLock
        System.out.println("TurnMultiplierLock is scanning... (TML)");
    }
}