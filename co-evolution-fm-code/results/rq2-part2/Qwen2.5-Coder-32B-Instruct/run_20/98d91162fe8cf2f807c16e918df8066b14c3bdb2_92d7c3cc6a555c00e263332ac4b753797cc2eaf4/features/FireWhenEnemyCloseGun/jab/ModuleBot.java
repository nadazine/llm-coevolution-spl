package jab;
import jab.module.Module;
import jab.gun.FireWhenEnemyCloseGun;
public class ModuleBot extends Module {
    public ModuleBot() {
        super();
        this.gun = new FireWhenEnemyCloseGun(this);
    }
}