package jab;

import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.module.Movement; /* added import */

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
    Targeting targeting;
    Movement movement;

    public ModuleBot() {
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
        targeting = new MouseTargeting(this);
        movement = new BasicWallsMovement(this); /* replaced with BasicWallsMovement */
    }
}