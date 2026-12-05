package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

public class WallsMovementWithWallSmoothingModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public WallsMovementWithWallSmoothingModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new WallsMovementWithWallSmoothing(this);
    }
}