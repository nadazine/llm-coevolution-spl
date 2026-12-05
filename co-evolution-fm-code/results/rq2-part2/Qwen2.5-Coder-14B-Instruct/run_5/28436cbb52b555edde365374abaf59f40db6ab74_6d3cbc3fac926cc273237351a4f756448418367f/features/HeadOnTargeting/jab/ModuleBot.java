package jab;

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
import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.MouseTargeting;

public class ModuleBot extends Module {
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
    HeadOnTargeting headOnTargeting = new HeadOnTargeting(this);
    LinearTargeting linearTargeting = new LinearTargeting(this);
    MouseTargeting mouseTargeting = new MouseTargeting(this);
}