package jab.radar;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;

public class WidthLock extends Radar {

    public WidthLock(Module bot) {
        super(bot);
    }

    @Override
    public void scan() {
        // Implement WidthLock scanning logic
        // Example: bot.setTurnRadarRight(bot.getBattleFieldWidth() / bot.getRadarTurnRemaining());
    }
}