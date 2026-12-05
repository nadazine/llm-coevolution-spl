package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class OscillatorMovement implements Movement{
 public OscillatorMovement(Module bot)  {}
 public void doMove()  {}
}
class OscillatorMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public OscillatorMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new OscillatorMovement(this);
    }
}