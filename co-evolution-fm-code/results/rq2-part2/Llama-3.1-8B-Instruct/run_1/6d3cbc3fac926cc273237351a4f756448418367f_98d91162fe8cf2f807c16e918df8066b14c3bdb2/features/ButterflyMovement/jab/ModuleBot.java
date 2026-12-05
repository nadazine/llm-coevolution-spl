package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class ButterflyMovement implements Movement{
 public ButterflyMovement(Module bot)  {}
 public void doMove()  {}
}
class ButterflyMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ButterflyMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new ButterflyMovement(this);
    }
}