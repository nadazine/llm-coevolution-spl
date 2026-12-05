package jab;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new MinimumPowerGunSelectEnemy(this);
}

package jab gun;

class MinimumPowerGun {} // Note: the class contents are provided in the corresponding files