package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class CircularRammingMovement implements Movement{
 public CircularRammingMovement(Module bot)  {}
 public void doMove()  {}
}
class CircularRammingMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public CircularRammingMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new CircularRammingMovement(this);
    }
}