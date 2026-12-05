package jab;

import jab.targeting.*;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Targeting targeting = new HeadOnTargeting(this);

    public void setTargeting(String targetingType) {
        switch (targetingType) {
            case "HeadOnTargeting":
                targeting = new HeadOnTargeting(this);
                break;
            case "LinearTargeting":
                targeting = new LinearTargeting(this);
                break;
            case "CircularTargeting":
                targeting = new CircularTargeting(this);
                break;
            case "PredictiveTargeting":
                targeting = new PredictiveTargeting(this);
                break;
            case "RandomTargeting":
                targeting = new RandomTargeting(this);
                break;
            case "NoTargeting":
                targeting = new NoTargeting(this);
                break;
            case "AngularTargeting":
                targeting = new AngularTargeting(this);
                break;
            case "SymbolicPatternMatcher":
                targeting = new SymbolicPatternMatcher(this);
                break;
            case "PatternMatching":
                targeting = new PatternMatching(this);
                break;
            case "PatternMatchingGun":
                targeting = new PatternMatchingGun(this);
                break;
            case "BulletShielding":
                targeting = new BulletShielding(this);
                break;
            case "AreaTargeting":
                targeting = new AreaTargeting(this);
                break;
            case "MouseTargeting":
                targeting = new MouseTargeting(this);
                break;
            default:
                targeting = new HeadOnTargeting(this);
                break;
        }
    }
}