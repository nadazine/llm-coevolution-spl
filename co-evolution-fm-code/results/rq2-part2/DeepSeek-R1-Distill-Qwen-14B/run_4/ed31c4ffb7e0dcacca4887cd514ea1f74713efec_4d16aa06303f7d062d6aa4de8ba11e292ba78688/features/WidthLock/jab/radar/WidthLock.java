package jab.radar;

import jab.module.Radar;
import jab.module.Module;

public class WidthLock implements Radar {

    Module bot;

    public WidthLock(Module bot) {
        this.bot = bot;
    }

    @Override
    public void scan(List<BotInfo> botsInfo) {
        // Implementation for WidthLock
        System.out.println("WidthLock is scanning... (W)");
    }
}