package jab;

public class ModuleBot {
    private Radar radar;
    private Targeting targeting;

    public ModuleBot() {
        // Determine which radar and targeting to use based on feature flags
        // Example: radar = new SpinningRadar();
        // Example: targeting = new LinearTargeting();
    }

    public void update() {
        radar.updateRadar();
        targeting.updateTarget();
    }
}