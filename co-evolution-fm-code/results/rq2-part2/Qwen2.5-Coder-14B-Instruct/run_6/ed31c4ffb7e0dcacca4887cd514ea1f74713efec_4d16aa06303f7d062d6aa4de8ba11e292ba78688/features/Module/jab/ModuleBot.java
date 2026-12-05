package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Radar radar;

    public void activateRadar(String radarType) {
        switch (radarType) {
            case "SpinningRadar":
                radar = new SpinningRadar(this);
                break;
            case "TheInfinityLockRadar":
                radar = new TheInfinityLockRadar(this);
                break;
            case "WidthLock":
                radar = new WidthLock(this);
                break;
            case "TurnMultiplierLock":
                radar = new TurnMultiplierLock(this);
                break;
            case "LazyLock":
                radar = new LazyLock(this);
                break;
            case "SpotlightLock":
                radar = new SpotlightLock(this);
                break;
            case "FancyRadar":
                radar = new FancyRadar(this);
                break;
            case "FactorLock":
                radar = new FactorLock(this);
                break;
            default:
                radar = new SpinningRadar(this);
        }
    }
}