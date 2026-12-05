package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class MinimumRiskMovement implements Movement{
 public MinimumRiskMovement(Module bot)  {}
 public void doMove()  {}
}
class MinimumRiskMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public MinimumRiskMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new MinimumRiskMovement(this);
    }
}