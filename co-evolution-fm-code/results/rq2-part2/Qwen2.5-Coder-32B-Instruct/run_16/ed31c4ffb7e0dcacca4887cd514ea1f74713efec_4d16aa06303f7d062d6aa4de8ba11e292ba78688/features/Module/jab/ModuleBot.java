package jab;

import jab.module.Radar;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        selectRadar();
        selectMovement();
        selectGun();
        selectTargeting();
        selectSelectEnemy();
    }

    protected void selectRadar() {
        String radarType = getProperty("radar", "SpinningRadar");
        switch (radarType) {
            case "SpinningRadar":
                radar = new jab.radar.SpinningRadar(this);
                break;
            case "TheInfinityLockRadar":
                radar = new jab.radar.TheInfinityLockRadar(this);
                break;
            case "WidthLock":
                radar = new jab.radar.WidthLock(this);
                break;
            case "TurnMultiplierLock":
                radar = new jab.radar.TurnMultiplierLock(this);
                break;
            case "LazyLock":
                radar = new jab.radar.LazyLock(this);
                break;
            case "SpotlightLock":
                radar = new jab.radar.SpotlightLock(this);
                break;
            case "FancyRadar":
                radar = new jab.radar.FancyRadar(this);
                break;
            case "FactorLock":
                radar = new jab.radar.FactorLock(this);
                break;
            case "MouseRadar":
                radar = new jab.radar.MouseRadar(this);
                break;
            default:
                radar = new jab.radar.SpinningRadar(this);
        }
    }

    // ... other methods (selectMovement, etc.)
}