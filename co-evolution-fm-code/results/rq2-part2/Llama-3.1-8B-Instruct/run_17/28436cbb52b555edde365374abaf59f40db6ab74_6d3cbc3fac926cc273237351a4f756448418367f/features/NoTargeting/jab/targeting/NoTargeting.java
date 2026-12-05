package jab.targeting;

import jab.module.SelectEnemy;

public class NoTargeting extends Targeting {

    public NoTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        // Implement no targeting logic
    }

}