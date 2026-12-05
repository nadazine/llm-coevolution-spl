package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

public class LinearRammingMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public LinearRammingMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new LinearRammingMovement(this);
    }
}