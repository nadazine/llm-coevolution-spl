package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class DistancingMovement implements Movement{
 public DistancingMovement(Module bot)  {}
 public void doMove()  {}
}
class DistancingMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public DistancingMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new DistancingMovement(this);
    }
}