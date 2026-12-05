package jab.module;

public class Module {
    // Other code ...

    private Radar radar;
    private Targeting targeting;

    public void init() {
        // Other code ... 

        radar = (Radar) selectRadar();
        targeting = (Targeting) selectTargeting();
    }

    private Radar selectRadar() {
        // Other code ... 

        Alt radarFeatures = (Alt) getRadarFeatures();
        if (radarFeatures != null) {
            return radarFeatures.newInstance(this);
        } else {
            return new MouseRadar();
        }
    }

    private Targeting selectTargeting() {
        // Other code ... 

        Alt targetingFeatures = (Alt) getTargetingFeatures();
        if (targetingFeatures != null) {
            return targetingFeatures.newInstance(this);
        } else {
            return new HeadOnTargeting();
        }
    }

    private Alt<Radar> getRadarFeatures() {
        // Other code ... 

        Alt<Radar> radarFeatures = new Alt<>();
        radarFeatures.add(new MouseRadar());
        radarFeatures.add(new TheInfinityLockRadar());
        radarFeatures.add(new WidthLock());
        radarFeatures.add(new TurnMultiplierLock());
        radarFeatures.add(new LazyLock());
        radarFeatures.add(new SpotlightLock());
        radarFeatures.add(new FancyRadar());
        radarFeatures.add(new FactorLock());
        return radarFeatures;
    }

    private Alt<Targeting> getTargetingFeatures() {
        // Other code ... 

        Alt<Targeting> targetingFeatures = new Alt<>();
        targetingFeatures.add(new HeadOnTargeting());
        // Add other targeting features here
        return targetingFeatures;
    }

}