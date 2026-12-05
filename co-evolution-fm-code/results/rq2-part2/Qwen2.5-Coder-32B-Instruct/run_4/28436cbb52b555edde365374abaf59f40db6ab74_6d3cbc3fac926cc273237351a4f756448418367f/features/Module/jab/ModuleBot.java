package jab;

import jab.module.SelectEnemy;
import jab.module.Targeting;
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

    SelectEnemy selectedSelectEnemy;
    Targeting selectedTargeting;

    public ModuleBot() {
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
        this.selectedTargeting = new MouseTargeting(this);
    }

    public void setTargeting(Targeting targeting) {
        this.selectedTargeting = targeting;
    }

    public void target() {
        this.selectedTargeting.target();
    }
}