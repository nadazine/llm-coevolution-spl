package jab;
import jab.module.Module;
import jab.gun.PowerAccordingToEnemyEnergyGun;
public class ModuleBot extends Module {
    public ModuleBot() {
        super();
        this.gun = new PowerAccordingToEnemyEnergyGun(this);
    }
}