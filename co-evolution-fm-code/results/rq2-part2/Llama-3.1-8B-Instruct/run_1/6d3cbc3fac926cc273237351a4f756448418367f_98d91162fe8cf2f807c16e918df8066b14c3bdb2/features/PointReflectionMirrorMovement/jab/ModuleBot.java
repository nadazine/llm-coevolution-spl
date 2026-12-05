package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class PointReflectionMirrorMovement implements Movement{
 public PointReflectionMirrorMovement(Module bot)  {}
 public void doMove()  {}
}
class PointReflectionMirrorMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public PointReflectionMirrorMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new PointReflectionMirrorMovement(this);
    }
}