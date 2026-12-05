package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Targeting;

public class AngularTargeting extends Targeting {

    public AngularTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        // The strategy for AngularTargeting is not provided, so no implementation is given. 
        // This is where you would put the logic for angular targeting.
    }

}