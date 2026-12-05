package jab.radar;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;

public class FactorLock extends Radar {

    public FactorLock(Module bot) {
        super(bot);
    }

    @Override
    public void scan() {
        // Implement FactorLock scanning logic
        // Example: bot.setTurnRadarRight(bot.getBattleFieldWidth() / 10);
    }
}