package jab;

import jab.module.Module;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this);
    Targeting targeting = new GuessFactorTargeting(this);

}