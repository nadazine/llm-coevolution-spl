package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class NoTargeting extends Targeting {

    public NoTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implementation for No Targeting
        System.out.println("No Targeting");
    }

}