package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class PerpendicularMovement implements Movement{
 public PerpendicularMovement(Module bot)  {}
 public void doMove()  {}
}
class PerpendicularMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public PerpendicularMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new PerpendicularMovement(this);
    }
}