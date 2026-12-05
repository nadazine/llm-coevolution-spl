package jab.radar;

import jab.module.Radar;
import jab.module.Module;

public class LazyLock implements Radar {

    Module bot;

    public LazyLock(Module bot) {
        this.bot = bot;
    }

    @Override
    public void scan(List<BotInfo> botsInfo) {
        // Implementation for LazyLock
        System.out.println("LazyLock is scanning... (Lazy)");
    }
}