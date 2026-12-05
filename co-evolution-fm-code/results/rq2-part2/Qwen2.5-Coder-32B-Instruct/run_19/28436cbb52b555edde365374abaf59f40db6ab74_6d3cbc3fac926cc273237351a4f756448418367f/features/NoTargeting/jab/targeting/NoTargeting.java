package jab.targeting;

import jab.module.Targeting;
import jab.module.Module;

public class NoTargeting extends Targeting {

    public NoTargeting(Module bot) {
        super(bot);
    }

    public void aim() {
        // Placeholder for no targeting logic (effectively dont aim)
    }
}