package jab;

public class ModuleBot extends Module {
    Radar selectedRadar;
    Targeting selectedTargeting;
    Movement selectedMovement;
    SelectEnemy selectedSelectEnemy;
    Gun selectedGun;

    public ModuleBot() {
        super();
        // Initialize the default radar
        selectedRadar = new SpinningRadar(this);
        selectedTargeting = new HeadOnTargeting(this);
        selectedMovement = new NoMovement(this);
        selectedSelectEnemy = new ClosestSelectEnemy(this);
        selectedGun = new CeaseFireGun(this);
    }

    // Method to change the radar
    public void changeRadar(String radarType) {
        switch (radarType) {
            case "SpinningRadar":
                selectedRadar = new SpinningRadar(this);
                break;
            case "TheInfinityLockRadar":
                selectedRadar = new TheInfinityLockRadar(this);
                break;
            case "WidthLock":
                selectedRadar = new WidthLock(this);
                break;
            case "TurnMultiplierLock":
                selectedRadar = new TurnMultiplierLock(this);
                break;
            case "LazyLock":
                selectedRadar = new LazyLock(this);
                break;
            case "SpotlightLock":
                selectedRadar = new SpotlightLock(this);
                break;
            case "FancyRadar":
                selectedRadar = new FancyRadar(this);
                break;
            case "FactorLock":
                selectedRadar = new FactorLock(this);
                break;
            default:
                throw new IllegalArgumentException("Unknown radar type: " + radarType);
        }
    }
}