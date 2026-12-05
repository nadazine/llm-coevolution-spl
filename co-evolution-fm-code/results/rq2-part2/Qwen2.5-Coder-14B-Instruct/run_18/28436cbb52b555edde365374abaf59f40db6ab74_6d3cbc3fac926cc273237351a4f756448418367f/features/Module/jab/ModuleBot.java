package jab;

import jab.module.*;

public class ModuleBot extends Module {
    Targeting selectedTargeting;

    public ModuleBot() {
        if (isHeadOnTargetingEnabled()) {
            selectedTargeting = new HeadOnTargeting(this);
        } else if (isLinearTargetingEnabled()) {
            selectedTargeting = new LinearTargeting(this);
        } else if (isCircularTargetingEnabled()) {
            selectedTargeting = new CircularTargeting(this);
        } else if (isPredictiveTargetingEnabled()) {
            selectedTargeting = new PredictiveTargeting(this);
        } else if (isRandomTargetingEnabled()) {
            selectedTargeting = new RandomTargeting(this);
        } else if (isNoTargetingEnabled()) {
            selectedTargeting = new NoTargeting(this);
        } else if (isAngularTargetingEnabled()) {
            selectedTargeting = new AngularTargeting(this);
        } else if (isSymbolicPatternMatchingEnabled()) {
            selectedTargeting = new SymbolicPatternMatcher(this);
        } else if (isPatternMatchingEnabled()) {
            selectedTargeting = new PatternMatching(this);
        } else if (isPatternMatchingGunEnabled()) {
            selectedTargeting = new PatternMatchingGun(this);
        } else if (isBulletShieldingEnabled()) {
            selectedTargeting = new BulletShielding(this);
        } else if (isAreaTargetingEnabled()) {
            selectedTargeting = new AreaTargeting(this);
        } else {
            selectedTargeting = new MouseTargeting(this);
        }
    }

    private boolean isHeadOnTargetingEnabled() {
        return // Check if HeadOnTargeting is enabled
    }

    private boolean isLinearTargetingEnabled() {
        return // Check if LinearTargeting is enabled
    }

    private boolean isCircularTargetingEnabled() {
        return // Check if CircularTargeting is enabled
    }

    private boolean isPredictiveTargetingEnabled() {
        return // Check if PredictiveTargeting is enabled
    }

    private boolean isRandomTargetingEnabled() {
        return // Check if RandomTargeting is enabled
    }

    private boolean isNoTargetingEnabled() {
        return // Check if NoTargeting is enabled
    }

    private boolean isAngularTargetingEnabled() {
        return // Check if AngularTargeting is enabled
    }

    private boolean isSymbolicPatternMatchingEnabled() {
        return // Check if SymbolicPatternMatcher is enabled
    }

    private boolean isPatternMatchingEnabled() {
        return // Check if PatternMatching is enabled
    }

    private boolean isPatternMatchingGunEnabled() {
        return // Check if PatternMatchingGun is enabled
    }

    private boolean isBulletShieldingEnabled() {
        return // Check if BulletShielding is enabled
    }

    private boolean isAreaTargetingEnabled() {
        return // Check if AreaTargeting is enabled
    }
}