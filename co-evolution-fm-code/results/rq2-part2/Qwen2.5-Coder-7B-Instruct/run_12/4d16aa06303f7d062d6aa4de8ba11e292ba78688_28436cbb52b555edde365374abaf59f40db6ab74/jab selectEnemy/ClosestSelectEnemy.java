package jab.selectEnemy;

import jab.module.BotInfo;
import jab.module.Module;

public class ClosestSelectEnemy extends SelectEnemy {

    public ClosestSelectEnemy(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        this.updateLastScanned();
    }
}