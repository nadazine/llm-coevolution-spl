package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class CornerMovement implements Movement{
 public CornerMovement(Module bot)  {}
 public void doMove()  {}
}
class CornerMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public CornerMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new CornerMovement(this);
    }
}