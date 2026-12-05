package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class VerticalMirrorMovement implements Movement{
 public VerticalMirrorMovement(Module bot)  {}
 public void doMove()  {}
}
class VerticalMirrorMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public VerticalMirrorMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new VerticalMirrorMovement(this);
    }
}