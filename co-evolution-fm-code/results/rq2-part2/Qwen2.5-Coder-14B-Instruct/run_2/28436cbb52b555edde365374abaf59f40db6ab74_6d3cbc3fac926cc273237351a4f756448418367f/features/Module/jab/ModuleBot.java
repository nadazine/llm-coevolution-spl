package jab;

import jab.module.Module;

public class ModuleBot extends Module {

    HeadOnTargeting headOnTargeting = new HeadOnTargeting(this);
    LinearTargeting linearTargeting = new LinearTargeting(this);
    CircularTargeting circularTargeting = new CircularTargeting(this);
    PredictiveTargeting predictiveTargeting = new PredictiveTargeting(this);
    RandomTargeting randomTargeting = new RandomTargeting(this);
    NoTargeting noTargeting = new NoTargeting(this);
    AngularTargeting angularTargeting = new AngularTargeting(this);
    SymbolicPatternMatcher symbolicPatternMatcher = new SymbolicPatternMatcher(this);
    PatternMatching patternMatching = new PatternMatching(this);
    PatternMatchingGun patternMatchingGun = new PatternMatchingGun(this);
    BulletShielding bulletShielding = new BulletShielding(this);
    AreaTargeting areaTargeting = new AreaTargeting(this);
    MouseTargeting mouseTargeting = new MouseTargeting(this);
}