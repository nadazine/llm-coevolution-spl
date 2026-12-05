package jab.radar;

import jab.module.Radar;
import jab.module.Module;

public class SpotlightLock implements Radar {

    Module bot;

    public SpotlightLock(Module bot) {
        this.bot = bot;
    }

    @Override
    public void scan(List<BotInfo> botsInfo) {
        // Implementation for SpotlightLock
        System.out.println("SpotlightLock is scanning... (*)");
    }
}