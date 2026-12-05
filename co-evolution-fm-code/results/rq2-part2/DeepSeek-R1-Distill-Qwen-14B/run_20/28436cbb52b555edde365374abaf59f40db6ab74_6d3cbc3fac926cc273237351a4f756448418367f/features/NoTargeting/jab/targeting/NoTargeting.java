package jab.targeting;

import jab.module.Module;

public class NoTargeting extends Targeting {
    public NoTargeting(Module bot) {
        super(bot);
    }

    public void aim() {
        // No targeting logic here
    }
}