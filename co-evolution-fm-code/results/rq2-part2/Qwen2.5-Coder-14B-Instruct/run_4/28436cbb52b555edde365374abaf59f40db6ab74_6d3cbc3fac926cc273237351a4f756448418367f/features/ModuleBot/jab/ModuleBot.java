package jab;

public class ModuleBot extends Module {
    // Existing targeting options
    private HeadOnTargeting headOnTargeting = new HeadOnTargeting(this);
    private LinearTargeting linearTargeting = new LinearTargeting(this);
    private MouseTargeting mouseTargeting = new MouseTargeting(this);

    // New targeting options
    private CircularTargeting circularTargeting = new CircularTargeting(this);
    private PredictiveTargeting predictiveTargeting = new PredictiveTargeting(this);
    private RandomTargeting randomTargeting = new RandomTargeting(this);
    private NoTargeting noTargeting = new NoTargeting(this);
    private AngularTargeting angularTargeting = new AngularTargeting(this);
    private SymbolicPatternMatcher symbolicPatternMatcher = new SymbolicPatternMatcher(this);
    private PatternMatching patternMatching = new PatternMatching(this);
    private PatternMatchingGun patternMatchingGun = new PatternMatchingGun(this);
    private BulletShielding bulletShielding = new BulletShielding(this);
    private AreaTargeting areaTargeting = new AreaTargeting(this);
}