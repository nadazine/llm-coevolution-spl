package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class RelativeMirrorMovement implements Movement{
 public RelativeMirrorMovement(Module bot)  {}
 public void doMove()  {}
}
class RelativeMirrorMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public RelativeMirrorMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new RelativeMirrorMovement(this);
    }
}