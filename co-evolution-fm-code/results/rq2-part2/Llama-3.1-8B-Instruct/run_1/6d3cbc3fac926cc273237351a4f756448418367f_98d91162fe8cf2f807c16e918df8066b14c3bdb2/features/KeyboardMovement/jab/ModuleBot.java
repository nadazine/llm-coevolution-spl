package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class KeyboardMovement implements Movement{
 public KeyboardMovement(Module bot)  {}
 public void doMove()  {}
}
class KeyboardMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public KeyboardMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new KeyboardMovement(this);
    }
}