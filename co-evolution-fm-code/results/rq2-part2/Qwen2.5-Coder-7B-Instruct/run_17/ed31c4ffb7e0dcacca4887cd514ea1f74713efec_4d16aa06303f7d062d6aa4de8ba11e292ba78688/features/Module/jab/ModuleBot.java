package jab;

public class ModuleBot extends Module {
    Radar lockingRadar;
    Targeting lockingTargeting;

    public ModuleBot() {
        lockingRadar = new SpinningRadar(); // Default radar implementation
        lockingTargeting = new HeadOnTargeting(); // Default targeting implementation
    }

    public void updateRadar(Radar radar) {
        lockingRadar = radar;
    }

    public void updateTargeting(Targeting targeting) {
        lockingTargeting = targeting;
    }

    public void lock() {
        lockingRadar.lock(this);
        lockingTargeting.lock(this);
    }
}