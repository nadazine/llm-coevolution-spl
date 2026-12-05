package jab;

import jab.module.Module;
import jab.module.ModuleBot;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Radar selectedRadar = new MouseRadar(this);
    Targeting selectedTargeting = new HeadOnTargeting(this);

    // New features
    Radar selectedTheInfinityLockRadar = new TheInfinityLockRadar(this);
    Radar selectedLazyLock = new LazyLock(this);
    Radar selectedFactorLock = new FactorLock(this);
    Radar selectedSpotlightLock = new SpotlightLock(this);
    Radar selectedTurnMultiplierLock = new TurnMultiplierLock(this);
    Radar selectedWidthLock = new WidthLock(this);

    // Add new features to the alt tag in the model.xml
    public void initFeatures() {
        super.initFeatures();
        selectedRadar = new TheInfinityLockRadar(this);
        // ... for all other new features
    }

}