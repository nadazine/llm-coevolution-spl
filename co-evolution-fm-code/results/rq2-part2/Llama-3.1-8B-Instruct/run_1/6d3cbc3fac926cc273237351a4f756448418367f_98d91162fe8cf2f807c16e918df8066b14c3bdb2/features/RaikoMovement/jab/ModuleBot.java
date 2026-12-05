package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class RaikoMovement implements Movement{
 public RaikoMovement(Module bot)  {}
 public void doMove()  {}
}
class RaikoMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public RaikoMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new RaikoMovement(this);
    }
}