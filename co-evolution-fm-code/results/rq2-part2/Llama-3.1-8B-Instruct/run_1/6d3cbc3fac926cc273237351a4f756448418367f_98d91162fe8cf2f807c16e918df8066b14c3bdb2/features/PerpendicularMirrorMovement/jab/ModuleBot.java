package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class PerpendicularMirrorMovement implements Movement{
 public PerpendicularMirrorMovement(Module bot)  {}
 public void doMove()  {}
}
class PerpendicularMirrorMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public PerpendicularMirrorMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new PerpendicularMirrorMovement(this);
    }
}