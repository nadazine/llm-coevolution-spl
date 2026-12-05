package jab.radar;

import jab.module.Radar;
import jab.module.Module;

public class SpinningRadar implements Radar {

    Module bot;

    public SpinningRadar(Module bot) {
        this.bot = bot;
    }

    @Override
    public void scan(List<BotInfo> botsInfo) {
        // Implementation for SpinningRadar
        System.out.println("SpinningRadar is scanning...");
    }
}