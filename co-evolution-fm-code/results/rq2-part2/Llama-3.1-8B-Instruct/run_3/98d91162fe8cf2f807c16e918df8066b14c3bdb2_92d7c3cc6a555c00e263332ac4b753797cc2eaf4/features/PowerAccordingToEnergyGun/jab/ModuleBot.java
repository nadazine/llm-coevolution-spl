package jab;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new PowerAccordingToEnergyGunSelectEnemy(this);
}

package jab gun;

class PowerAccordingToEnergyGun {} // Note: the class contents are provided in the corresponding files