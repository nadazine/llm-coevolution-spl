package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class AntiGravityMovement implements Movement{
 public AntiGravityMovement(Module bot)  {}
 public void doMove()  {}
}
class AntiGravityMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public AntiGravityMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new AntiGravityMovement(this);
    }
}