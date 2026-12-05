package jab.radar;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;

public class TurnMultiplierLock extends Radar {

    public TurnMultiplierLock(Module bot) {
        super(bot);
    }

    @Override
    public void scan() {
        // Implement TurnMultiplierLock scanning logic
        // Example: bot.setTurnRadarRight(bot.getGunTurnRemaining() * 2);
    }
}