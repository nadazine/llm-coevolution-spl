package jab;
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
    // Select a targeting strategy
    Targeting selectedTargeting = new CircularTargeting(this);
    // Targeting selectedTargeting = new HeadOnTargeting(this);
    // Targeting selectedTargeting = new LinearTargeting(this);
    // Targeting selectedTargeting = new MouseTargeting(this);
    // Targeting selectedTargeting = new PredictiveTargeting(this);
    // Targeting selectedTargeting = new RandomTargeting(this);
    // Targeting selectedTargeting = new NoTargeting(this);
    // Targeting selectedTargeting = new AngularTargeting(this);
    // Targeting selectedTargeting = new SymbolicPatternMatcher(this);
    // Targeting selectedTargeting = new PatternMatching(this);
    // Targeting selectedTargeting = new PatternMatchingGun(this);
    // Targeting selectedTargeting = new BulletShielding(this);
    // Targeting selectedTargeting = new AreaTargeting(this);
}