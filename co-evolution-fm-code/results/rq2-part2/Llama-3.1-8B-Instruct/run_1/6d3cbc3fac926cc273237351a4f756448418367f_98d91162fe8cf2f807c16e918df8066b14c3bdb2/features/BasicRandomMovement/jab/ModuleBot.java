package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

public class BasicRandomMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public BasicRandomMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new BasicRandomMovement(this);
    }
}