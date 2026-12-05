package jab;
import jab.module.Module;
import jab.gun.MinimumPowerGun;
public class ModuleBot extends Module {
    public ModuleBot() {
        super();
        this.gun = new MinimumPowerGun(this);
    }
}