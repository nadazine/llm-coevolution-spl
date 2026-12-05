package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

public class BasicWallsMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public BasicWallsMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new BasicWallsMovement(this);
    }
}