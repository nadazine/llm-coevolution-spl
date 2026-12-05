package jab;
import jab.module.Module;
import jab.gun.ChaseBullet;
public class ModuleBot extends Module {
    public ModuleBot() {
        super();
        this.gun = new ChaseBullet(this);
    }
}