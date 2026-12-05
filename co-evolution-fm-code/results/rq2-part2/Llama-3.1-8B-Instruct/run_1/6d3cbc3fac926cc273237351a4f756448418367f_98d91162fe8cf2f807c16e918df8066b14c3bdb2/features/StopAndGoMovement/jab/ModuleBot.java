package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class StopAndGoMovement implements Movement{
 public StopAndGoMovement(Module bot)  {}
 public void doMove()  {}
}
class StopAndGoMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public StopAndGoMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new StopAndGoMovement(this);
    }
}