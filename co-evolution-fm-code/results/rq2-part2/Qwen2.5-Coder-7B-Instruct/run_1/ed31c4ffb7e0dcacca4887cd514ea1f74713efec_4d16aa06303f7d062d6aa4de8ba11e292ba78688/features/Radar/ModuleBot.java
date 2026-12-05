package jab;

import radar.RadarStrategy;

public class ModuleBot extends Module {
    RadarStrategy radarStrategy;

    public ModuleBot() {
        // Initialize radarStrategy based on the feature model
        radarStrategy = new SpinningRadar(); // Default strategy
    }

    public void updateRadarStrategy(String strategyName) {
        switch (strategyName) {
            case "TheInfinityLockRadar":
                radarStrategy = new TheInfinityLockRadar();
                break;
            case "WidthLock":
                radarStrategy = new WidthLock();
                break;
            case "TurnMultiplierLock":
                radarStrategy = new TurnMultiplierLock();
                break;
            case "LazyLock":
                radarStrategy = new LazyLock();
                break;
            case "SpotlightLock":
                radarStrategy = new SpotlightLock();
                break;
            case "FancyRadar":
                radarStrategy = new FancyRadar();
                break;
            case "FactorLock":
                radarStrategy = new FactorLock();
                break;
            default:
                radarStrategy = new SpinningRadar();
                break;
        }
    }

    public void trackRadar(BotInfo botInfo) {
        radarStrategy.track(botInfo);
    }
}