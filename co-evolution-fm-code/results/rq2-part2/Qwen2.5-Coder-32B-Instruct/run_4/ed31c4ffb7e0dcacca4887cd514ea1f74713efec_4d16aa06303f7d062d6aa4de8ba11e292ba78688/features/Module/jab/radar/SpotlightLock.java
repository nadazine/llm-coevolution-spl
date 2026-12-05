package jab.radar;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;

public class SpotlightLock extends Radar {

    public SpotlightLock(Module bot) {
        super(bot);
    }

    @Override
    public void scan() {
        // Implement SpotlightLock scanning logic
        // Example: bot.setTurnRadarRight(10.0);
    }
}