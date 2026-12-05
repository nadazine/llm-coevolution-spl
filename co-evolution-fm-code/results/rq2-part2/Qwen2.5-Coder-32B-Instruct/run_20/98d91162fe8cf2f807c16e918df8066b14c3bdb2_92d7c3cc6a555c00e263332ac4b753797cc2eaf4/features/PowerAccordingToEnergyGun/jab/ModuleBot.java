package jab;
import jab.module.Module;
import jab.gun.PowerAccordingToEnergyGun;
public class ModuleBot extends Module {
    public ModuleBot() {
        super();
        this.gun = new PowerAccordingToEnergyGun(this);
    }
}