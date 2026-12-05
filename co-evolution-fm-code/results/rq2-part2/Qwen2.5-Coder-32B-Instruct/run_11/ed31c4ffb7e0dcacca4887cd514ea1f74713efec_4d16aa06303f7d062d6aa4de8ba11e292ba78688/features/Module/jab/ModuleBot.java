package jab;

import jab.module.Radar;
import jab.radar.SpinningRadar;
import jab.radar.TheInfinityLockRadar;
import jab.radar.WidthLock;
import jab.radar.TurnMultiplierLock;
import jab.radar.LazyLock;
import jab.radar.SpotlightLock;
import jab.radar.FancyRadar;
import jab.radar.FactorLock;
import jab.radar.MouseRadar;

public class ModuleBot extends Module {

    Radar selectedRadar;

    public ModuleBot() {
        switch (getRadarFeature()) {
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
            case "MouseRadar":
                selectedRadar = new MouseRadar(this);
                break;
            default:
                selectedRadar = new SpinningRadar(this);
                break;
        }
    }

    private String getRadarFeature() {
        // Logic to determine which radar feature is selected
        // This might involve reading from properties or some other configuration
        return "SpinningRadar"; // Placeholder return
    }
}