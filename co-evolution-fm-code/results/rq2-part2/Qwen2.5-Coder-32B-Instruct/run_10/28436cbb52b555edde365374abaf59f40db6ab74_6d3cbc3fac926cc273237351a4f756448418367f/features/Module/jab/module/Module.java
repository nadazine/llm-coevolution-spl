package jab.module;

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

public class Module {

   // ... existing fields and methods

   // Example field for each new targeting option
   public CircularTargeting circularTargeting = new CircularTargeting(this);
   public PredictiveTargeting predictiveTargeting = new PredictiveTargeting(this);
   public RandomTargeting randomTargeting = new RandomTargeting(this);
   public NoTargeting noTargeting = new NoTargeting(this);
   public AngularTargeting angularTargeting = new AngularTargeting(this);
   public SymbolicPatternMatcher symbolicPatternMatcher = new SymbolicPatternMatcher(this);
   public PatternMatching patternMatching = new PatternMatching(this);
   public PatternMatchingGun patternMatchingGun = new PatternMatchingGun(this);
   public BulletShielding bulletShielding = new BulletShielding(this);
   public AreaTargeting areaTargeting = new AreaTargeting(this);

   // ... existing constructor and methods
}