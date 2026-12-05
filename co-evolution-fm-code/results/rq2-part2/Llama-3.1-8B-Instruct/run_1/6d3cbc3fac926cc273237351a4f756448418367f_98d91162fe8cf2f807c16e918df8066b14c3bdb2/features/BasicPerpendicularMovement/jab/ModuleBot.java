package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class BasicPerpendicularMovement implements Movement{
 public BasicPerpendicularMovement(Module bot)  {}
 public void doMove()  {}
}
class BasicPerpendicularMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public BasicPerpendicularMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new BasicPerpendicularMovement(this);
    }
}