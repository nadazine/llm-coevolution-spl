package jab;

import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.CircularTargeting;
import jab.targeting.PredictiveTargeting;
import jab.targeting.RandomTargeting;
import jab.targeting.NoTargeting;
import jab.targeting.AngularTargeting;
import jab.targeting.SymbolicPatternMatcher;
import jab.targeting.PatternMatching;
import jab.targeting.PatternMatchingGun;
import jab.targeting.BulletShielding;
import jab.targeting.AreaTargeting;
import jab.targeting.MouseTargeting;

public class ModuleBot extends Module {
    private Targeting targeting;

    public ModuleBot(Targeting targeting) {
        this.targeting = targeting;
    }

    public void execute() {
        targeting.target();
    }
}