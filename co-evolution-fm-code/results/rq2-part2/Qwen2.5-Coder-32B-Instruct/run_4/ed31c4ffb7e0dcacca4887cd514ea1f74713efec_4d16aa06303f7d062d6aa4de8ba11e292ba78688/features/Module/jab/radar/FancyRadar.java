package jab.radar;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;

public class FancyRadar extends Radar {

    public FancyRadar(Module bot) {
        super(bot);
    }

    @Override
    public void scan() {
        // Implement FancyRadar scanning logic
        // Example: bot.setTurnRadarRight(bot.getBattleFieldWidth() / 2);
    }
}