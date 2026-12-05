package jab;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new PowerAccordingToEnemyEnergyGunSelectEnemy(this);
}

package jab gun;

class PowerAccordingToEnemyEnergyGun {} // Note: the class contents are provided in the corresponding files