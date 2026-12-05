package jab.radar;

import jab.module.Radar;
import jab.module.Module;

public class TheInfinityLockRadar implements Radar {

    Module bot;

    public TheInfinityLockRadar(Module bot) {
        this.bot = bot;
    }

    @Override
    public void scan(List<BotInfo> botsInfo) {
        // Implementation for TheInfinityLockRadar
        System.out.println("TheInfinityLockRadar is scanning... (∞)");
    }
}