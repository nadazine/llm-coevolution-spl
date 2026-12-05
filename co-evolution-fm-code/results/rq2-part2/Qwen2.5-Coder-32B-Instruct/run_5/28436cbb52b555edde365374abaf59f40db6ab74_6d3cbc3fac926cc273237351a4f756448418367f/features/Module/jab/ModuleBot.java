package jab;
import jab.module.SelectEnemy;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.Gun;
import jab.module.Targeting;
import jab.module.Module;
public class ModuleBot extends Module {
    public ModuleBot() {
        // Initialize appropriate targeting strategy
    }
    public void initTargeting(Targeting targeting) {
        this.targeting = targeting;
    }
    // Other existing configurations can be retained
}