package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class EnemyDodgingMovement implements Movement{
 public EnemyDodgingMovement(Module bot)  {}
 public void doMove()  {}
}
class EnemyDodgingMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public EnemyDodgingMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new EnemyDodgingMovement(this);
    }
}