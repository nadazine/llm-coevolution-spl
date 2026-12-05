package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class CircularTargeting extends Targeting {

    public CircularTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implement circular targeting logic here
        System.out.println("Circular Targeting");
    }

}