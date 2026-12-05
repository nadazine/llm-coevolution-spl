package jab.targeting;

import jab.module.Bot;
import jab.module.Gun;
import jab.radar.Radar;
import jab.targeting.Targeting;
import jab.targeting.PatternMatching.PatternMatching;
import java.util.UUID;

public class PatternMatchingGun extends PatternMatching {
    @Override
    public void collectBullets() {
        // Existing logic
    }

    @Override
    public void elevationExperimentation() {
        // Existing logic for gun movement
    }

    @Override
    public void fire() {
        // Firing logic using patternMatchingGun
        String patternID = UUID.randomUUID().toString();
        Radar.switchRadar(getRawRadar(), this.radar.getAvailableRadarType(), patternID);
    }
}