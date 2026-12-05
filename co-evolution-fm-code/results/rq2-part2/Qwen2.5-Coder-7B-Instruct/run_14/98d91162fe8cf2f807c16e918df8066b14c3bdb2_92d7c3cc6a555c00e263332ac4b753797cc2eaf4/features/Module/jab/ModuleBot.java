package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Targeting;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Targeting targeting;

    public ModuleBot() {
        // Initialize features based on feature model
        selectedSelectEnemy = new ClosestSelectEnemy(this);
        targeting = new GuessFactorTargeting(this);
    }

    public void execute() {
        selectedSelectEnemy.select();
        targeting.target();
    }
}