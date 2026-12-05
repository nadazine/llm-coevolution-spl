package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import jab.selectEnemy.GuessFactorTargeting;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        this.selectedSelectEnemy = new GuessFactorTargeting(this.radar, this);
    }

    public void select() {
        selectedSelectEnemy.select();
    }
}