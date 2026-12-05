package jab.radar;

import jab.module.Radar;
import jab.module.Module;

public class FactorLock implements Radar {

    Module bot;

    public FactorLock(Module bot) {
        this.bot = bot;
    }

    @Override
    public void scan(List<BotInfo> botsInfo) {
        // Implementation for FactorLock
        System.out.println("FactorLock is scanning... (F)");
    }
}