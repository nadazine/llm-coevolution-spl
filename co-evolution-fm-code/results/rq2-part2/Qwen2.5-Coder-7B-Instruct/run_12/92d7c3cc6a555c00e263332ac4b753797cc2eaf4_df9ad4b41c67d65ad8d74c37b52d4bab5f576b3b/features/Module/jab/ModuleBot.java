package jab;

import jab.module.BulletInfo;
import jab.module.Module;
import jab.targeting.AngleField;
import jab.targeting.GuessFactorTargeting;
import jab.targeting.NoTargeting;
import jab.targeting.PatternMatching;
import jab.targeting.RandomTargeting;
import jab.movement.NoMovement;
import jab.movement.PatternMatchingMovement;
import jab.movement.RandomAreaMovement;
import jab.movement.RandomTargeting;

public class ModuleBot extends Module {

    public ModuleBot() {
        targeting = new GuessFactorTargeting();
        movement = new RandomAreaMovement();
    }

}