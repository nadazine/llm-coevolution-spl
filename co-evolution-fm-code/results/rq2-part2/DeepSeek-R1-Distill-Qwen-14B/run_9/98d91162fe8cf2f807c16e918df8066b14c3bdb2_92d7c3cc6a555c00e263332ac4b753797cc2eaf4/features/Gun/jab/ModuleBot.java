package jab;

public class ModuleBot extends Module {
    Gun selectedGun;

    public ModuleBot() {
        selectedGun = new MaximumPowerGun(this);
        // Additional gun instances can be added here
    }
}