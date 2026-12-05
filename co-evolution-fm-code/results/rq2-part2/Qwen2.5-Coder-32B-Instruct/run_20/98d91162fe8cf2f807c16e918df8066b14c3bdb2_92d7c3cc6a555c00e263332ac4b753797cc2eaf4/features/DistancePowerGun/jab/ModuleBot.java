package jab;
import jab.module.Module;
import jab.gun.DistancePowerGun;
public class ModuleBot extends Module {
    public ModuleBot() {
        super();
        this.gun = new DistancePowerGun(this);
    }
}