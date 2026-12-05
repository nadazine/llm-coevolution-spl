package jab;

import jab.module.SelectEnemy;
import jab.module.Targeting;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Targeting selectedTargeting;

    public ModuleBot() {
        // Initialize the selected targeting strategy
        switch (botProperties.getProperty("targeting").toLowerCase()) {
            case "headontargeting":
                selectedTargeting = new jab.targeting.HeadOnTargeting(this);
                break;
            case "lineartargeting":
                selectedTargeting = new jab.targeting.LinearTargeting(this);
                break;
            case "circular":
                selectedTargeting = new jab.targeting.CircularTargeting(this);
                break;
            case "predictive":
                selectedTargeting = new jab.targeting.PredictiveTargeting(this);
                break;
            case "random":
                selectedTargeting = new jab.targeting.RandomTargeting(this);
                break;
            case "notargeting":
                selectedTargeting = new jab.targeting.NoTargeting(this);
                break;
            case "angulartargeting":
                selectedTargeting = new jab.targeting.AngularTargeting(this);
                break;
            case "symbolicpatternmatcher":
                selectedTargeting = new jab.targeting.SymbolicPatternMatcher(this);
                break;
            case "patternmatching":
                selectedTargeting = new jab.targeting.PatternMatching(this);
                break;
            case "patternmatchinggun":
                selectedTargeting = new jab.targeting.PatternMatchingGun(this);
                break;
            case "bulletshielding":
                selectedTargeting = new jab.targeting.BulletShielding(this);
                break;
            case "areatargeting":
                selectedTargeting = new jab.targeting.AreaTargeting(this);
                break;
            case "mousetargeting":
                selectedTargeting = new jab.targeting.MouseTargeting(this);
                break;
            default:
                selectedTargeting = new jab.targeting.LinearTargeting(this);
                break;
        }

        // Initialize the selected selectEnemy strategy
        switch (botProperties.getProperty("selectEnemy").toLowerCase()) {
            // ... existing selectEnemy strategy initialization logic ...
        }
    }

    @Override
    public void run() {
        while (true) {
            // ... existing run logic ...
            selectedTargeting.target();
            // ... existing run logic ...
        }
    }
}