package jab.radar;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;

public class LazyLock extends Radar {

    public LazyLock(Module bot) {
        super(bot);
    }

    @Override
    public void scan() {
        // Implement LazyLock scanning logic
        // Example: bot.setTurnRadarRight(5.0 * bot.getGunTurnRemaining());
    }
}