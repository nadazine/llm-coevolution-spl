package jab;

import jab.module.Gun;
import jab.module.Targeting;

public class ModuleBot extends Module {

    Gun selectedGun;
    Targeting selectedTargeting;

    public ModuleBot() {
        // Initialize Gun and Targeting based on the selected features
        selectedGun = new MaximumPowerGun(this); // Default gun
        selectedTargeting = new NoTargeting(this); // Default targeting
    }

    public void setGun(Gun gun) {
        this.selectedGun = gun;
    }

    public void setTargeting(Targeting targeting) {
        this.selectedTargeting = targeting;
    }

    @Override
    public void run() {
        while (true) {
            selectedGun.fire();
            selectedTargeting.target();
            execute();
        }
    }
}