package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import jab.radar.SpinningRadar;
import jab.radar.TheInfinityLockRadar;
import jab.radar.WidthLock;
import jab.radar.TurnMultiplierLock;
import jab.radar.LazyLock;
import jab.radar.SpotlightLock;
import jab.radar.FancyRadar;
import jab.radar.FactorLock;
import jab.radar.MouseRadar;

import java.util.Iterator;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Radar selectedRadar;

    public ModuleBot() {
        initRadar();
    }

    public void switchRadar(String radarType) {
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
            case "MouseRadar":
                selectedRadar = new MouseRadar(this);
                break;
            default:
                selectedRadar = new SpinningRadar(this);
        }
    }

    public void initRadar() {
        // Initialize the radar based on configuration or default settings
    }
}