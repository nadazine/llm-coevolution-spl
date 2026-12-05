package jab.targeting;

import jab.module.BulletInfo;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;
import jab.module.Targeting;

public class NoTargeting extends Targeting {

    public NoTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        // Implement no targeting logic here
    }

}