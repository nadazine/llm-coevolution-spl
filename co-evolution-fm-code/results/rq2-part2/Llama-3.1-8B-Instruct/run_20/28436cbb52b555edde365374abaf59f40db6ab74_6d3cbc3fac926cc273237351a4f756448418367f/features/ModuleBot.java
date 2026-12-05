{"package jab;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {

    public ModuleBot() {}

    public Movement movement = new NoMovement(this);

    // Add new targeting features

    public Targeting targeting = new MouseTargeting(this);
    
    // Add new targeting features

    public Targeting circularTargeting = new CircularTargeting(this);
    public Targeting predictiveTargeting = new PredictiveTargeting(this);
    public Targeting randomTargeting = new RandomTargeting(this);
    public Targeting noTargeting = new NoTargeting(this);
    public Targeting angularTargeting = new AngularTargeting(this);
    public Targeting symbolicPatternMatcher = new SymbolicPatternMatcher(this);
    public Targeting patternMatching = new PatternMatching(this);
    public Targeting patternMatchingGun = new PatternMatchingGun(this);
    public Targeting bulletShielding = new BulletShielding(this);
    public Targeting areaTargeting = new AreaTargeting(this);
    public Targeting targetingStrategy;

    public void setTargetingStrategy(Targeting t) {
        targetingStrategy = t;
    }

}
}