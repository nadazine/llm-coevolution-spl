package jab;
import jab.module.Module;
import jab.targeting.AngularTargeting;
import jab.targeting.AreaTargeting;
import jab.targeting.BulletShielding;
import jab.targeting.CircularTargeting;
import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.MouseTargeting;
import jab.targeting.NoTargeting;
import jab.targeting.PatternMatching;
import jab.targeting.PatternMatchingGun;
import jab.targeting.PredictiveTargeting;
import jab.targeting.RandomTargeting;
import jab.targeting.SymbolicPatternMatcher;

public class ModuleBot extends Module {
    Targeting selectedTargeting;

    public ModuleBot() {
        setSelectedTargeting(new HeadOnTargeting(this)); // Default targeting
    }

    public void setSelectedTargeting(Targeting targeting) {
        this.selectedTargeting = targeting;
    }

    public void aim() {
        selectedTargeting.aim();
    }
}