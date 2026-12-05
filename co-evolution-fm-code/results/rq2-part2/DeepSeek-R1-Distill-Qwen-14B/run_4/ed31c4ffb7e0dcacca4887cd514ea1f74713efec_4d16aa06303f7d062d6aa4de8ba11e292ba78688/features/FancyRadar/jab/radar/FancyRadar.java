package jab.radar;

import jab.module.Radar;
import jab.module.Module;

public class FancyRadar implements Radar {

    Module bot;

    public FancyRadar(Module bot) {
        this.bot = bot;
    }

    @Override
    public void scan(List<BotInfo> botsInfo) {
        // Implementation for FancyRadar
        System.out.println("FancyRadar is scanning... (Fancy)");
    }
}