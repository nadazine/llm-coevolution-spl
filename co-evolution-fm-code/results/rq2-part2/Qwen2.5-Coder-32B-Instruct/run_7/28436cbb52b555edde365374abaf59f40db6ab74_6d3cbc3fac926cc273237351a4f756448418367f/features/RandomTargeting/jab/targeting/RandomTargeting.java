package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class RandomTargeting extends Targeting {

    public RandomTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implement random targeting logic here
        System.out.println("Random Targeting");
    }

}