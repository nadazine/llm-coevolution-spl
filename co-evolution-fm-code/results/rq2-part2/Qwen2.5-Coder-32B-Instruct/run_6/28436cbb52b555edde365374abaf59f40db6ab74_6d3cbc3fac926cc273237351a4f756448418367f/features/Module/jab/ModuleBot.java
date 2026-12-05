package jab;

import jab.module.Module;
import jab.module.Targeting;
import jab.targeting.CircularTargeting;
import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.MouseTargeting;
import jab.targeting.PredictiveTargeting;
import jab.targeting.RandomTargeting;
import jab.targeting.NoTargeting;
import jab.targeting.AngularTargeting;
import jab.targeting.SymbolicPatternMatcher;
import jab.targeting.PatternMatching;
import jab.targeting.PatternMatchingGun;
import jab.targeting.BulletShielding;
import jab.targeting.AreaTargeting;

public class ModuleBot extends Module {
    private Targeting selectedTargeting;

    public ModuleBot() {
        String targetingFeature = System.getProperty("targeting.feature");
        switch (targetingFeature) {
            case "CircularTargeting":
                selectedTargeting = new CircularTargeting(this);
                break;
            case "PredictiveTargeting":
                selectedTargeting = new PredictiveTargeting(this);
                break;
            case "RandomTargeting":
                selectedTargeting = new RandomTargeting(this);
                break;
            case "NoTargeting":
                selectedTargeting = new NoTargeting(this);
                break;
            case "AngularTargeting":
                selectedTargeting = new AngularTargeting(this);
                break;
            case "SymbolicPatternMatcher":
                selectedTargeting = new SymbolicPatternMatcher(this);
                break;
            case "PatternMatching":
                selectedTargeting = new PatternMatching(this);
                break;
            case "PatternMatchingGun":
                selectedTargeting = new PatternMatchingGun(this);
                break;
            case "BulletShielding":
                selectedTargeting = new BulletShielding(this);
                break;
            case "AreaTargeting":
                selectedTargeting = new AreaTargeting(this);
                break;
            case "MouseTargeting":
                selectedTargeting = new MouseTargeting(this);
                break;
            case "HeadOnTargeting":
                selectedTargeting = new HeadOnTargeting(this);
                break;
            case "LinearTargeting":
                selectedTargeting = new LinearTargeting(this);
                break;
            default:
                throw new IllegalArgumentException("Unknown targeting feature: " + targetingFeature);
        }
    }

    @Override
    public void run() {
        // Main bot logic
        while (true) {
            selectedTargeting.target();
            execute();
        }
    }
}