package jab.radar;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;

public class TheInfinityLockRadar extends Radar {

    public TheInfinityLockRadar(Module bot) {
        super(bot);
    }

    @Override
    public void scan() {
        // Implement TheInfinityLockRadar scanning logic
        // Example: bot.setTurnRadarRight(Double.POSITIVE_INFINITY);
    }
}