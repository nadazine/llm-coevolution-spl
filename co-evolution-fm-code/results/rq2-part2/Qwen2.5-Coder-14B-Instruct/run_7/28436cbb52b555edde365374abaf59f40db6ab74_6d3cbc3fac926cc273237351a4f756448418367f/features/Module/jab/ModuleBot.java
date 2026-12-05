package jab;

import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Targeting;

public class ModuleBot extends Module {

    Targeting selectedTargeting;

    public ModuleBot(String feature) {
        super(feature);

        switch (feature) {
            case "HeadOnTargeting":
                selectedTargeting = new HeadOnTargeting(this);
                break;
            case "LinearTargeting":
                selectedTargeting = new LinearTargeting(this);
                break;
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
            case "AreaTargeting":
                selectedTargeting = new AreaTargeting(this);
                break;
            case "MouseTargeting":
                selectedTargeting = new MouseTargeting(this);
                break;
        }
    }

    public void target() {
        if (selectedTargeting != null) {
            selectedTargeting.target();
        }
    }
}