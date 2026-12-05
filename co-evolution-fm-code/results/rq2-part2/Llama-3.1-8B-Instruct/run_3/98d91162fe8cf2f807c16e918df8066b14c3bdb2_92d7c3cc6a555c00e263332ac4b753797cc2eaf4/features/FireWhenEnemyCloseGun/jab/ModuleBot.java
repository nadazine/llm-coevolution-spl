package jab;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new FireWhenEnemyCloseGunSelectEnemy(this);
}

package jab gun;

class FireWhenEnemyCloseGun {} // Note: the class contents are provided in the corresponding files