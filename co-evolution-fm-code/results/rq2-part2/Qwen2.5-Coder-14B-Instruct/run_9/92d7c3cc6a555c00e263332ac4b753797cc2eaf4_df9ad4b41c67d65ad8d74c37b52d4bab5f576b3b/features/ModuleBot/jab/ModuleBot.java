package jab;

import jab.module.Module;
import jab.module.Targeting;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Targeting targeting = new GuessFactorTargeting(this);

}