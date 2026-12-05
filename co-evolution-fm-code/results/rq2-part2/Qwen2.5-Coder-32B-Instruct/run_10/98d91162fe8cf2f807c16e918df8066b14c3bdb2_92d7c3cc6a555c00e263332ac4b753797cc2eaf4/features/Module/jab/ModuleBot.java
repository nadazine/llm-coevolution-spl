package jab;

import jab.module.Part;
import jab.module.Gun;
import jab.module.Movement;
import jab.module.SelectEnemy;
import jab.module.Radar;
import jab.module.Targeting;
import jab.module.Special;
import jab.module.Module;

public class ModuleBot extends Module {
    Gun selectedGun = new jab.gun.MaximumPowerGun(this);
    Movement selectedMovement;
    SelectEnemy selectedSelectEnemy;
    Radar selectedRadar;
    Targeting selectedTargeting;
    Special selectedSpecial;
    
    public ModuleBot() {
        super();
        // Default constructor setup
    }

    // Other methods of the class
}