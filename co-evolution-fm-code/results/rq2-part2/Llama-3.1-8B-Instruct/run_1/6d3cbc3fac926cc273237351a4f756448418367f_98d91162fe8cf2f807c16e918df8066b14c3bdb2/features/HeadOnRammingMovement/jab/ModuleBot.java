package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

public class HeadOnRammingMovementModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public HeadOnRammingMovementModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.moveStrategy = new HeadOnRammingMovement(this);
    }
}