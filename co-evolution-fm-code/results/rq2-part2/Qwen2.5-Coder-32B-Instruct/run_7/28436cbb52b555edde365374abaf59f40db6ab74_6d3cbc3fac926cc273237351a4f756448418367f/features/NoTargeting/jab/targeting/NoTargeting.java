package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class NoTargeting extends Targeting {

    public NoTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implement no targeting logic here
        System.out.println("No Targeting");
    }

}