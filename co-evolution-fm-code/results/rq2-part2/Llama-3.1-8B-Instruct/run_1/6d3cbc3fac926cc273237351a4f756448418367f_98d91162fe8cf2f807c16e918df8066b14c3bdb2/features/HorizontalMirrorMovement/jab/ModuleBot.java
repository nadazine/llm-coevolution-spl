package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class HorizontalMirrorMovement implements Movement{
 public HorizontalMirrorMovement(Module bot)  {}
 public void doMove()  {}
}
class HorizontalMirrorMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public HorizontalMirrorMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new HorizontalMirrorMovement(this);
    }
}