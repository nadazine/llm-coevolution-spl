package jab;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new DistancePowerGunSelectEnemy(this);
}

package jab gun;

class DistancePowerGun {} // Note: the class contents are provided in the corresponding files