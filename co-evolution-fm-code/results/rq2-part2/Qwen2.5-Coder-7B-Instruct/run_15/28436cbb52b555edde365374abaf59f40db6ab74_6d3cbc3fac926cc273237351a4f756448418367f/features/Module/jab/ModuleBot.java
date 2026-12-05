package jab;

import jab.targeting.CircularTargeting;
import jab.targeting.PredictiveTargeting;
import jab.targeting.NoTargeting;
import jab.targeting.AngularTargeting;
import jab.targeting.SymbolicPatternMatcher;
import jab.targeting.PatternMatching;
import jab.targeting.PatternMatchingGun;
import jab.targeting.BulletShielding;
import jab.targeting.AreaTargeting;

public class ModuleBot {
	private CircularTargeting circularTargeting;
	private PredictiveTargeting predictiveTargeting;
	private NoTargeting noTargeting;
	private AngularTargeting angularTargeting;
	private SymbolicPatternMatcher symbolicPatternMatcher;
	private PatternMatching patternMatching;
	private PatternMatchingGun patternMatchingGun;
	private BulletShielding bulletShielding;
	private AreaTargeting areaTargeting;

	public ModuleBot() {
		circularTargeting = new CircularTargeting(this);
		predictiveTargeting = new PredictiveTargeting(this);
		noTargeting = new NoTargeting(this);
		angularTargeting = new AngularTargeting(this);
		symbolicPatternMatcher = new SymbolicPatternMatcher(this);
		patternMatching = new PatternMatching(this);
		patternMatchingGun = new PatternMatchingGun(this);
		bulletShielding = new BulletShielding(this);
		areaTargeting = new AreaTargeting(this);
	}

	// Additional methods and properties can be added here

}

// Other existing classes can remain unchanged