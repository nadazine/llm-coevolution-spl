package jab;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ChaseBulletSelectEnemy(this);
}

package jab gun;

class ChaseBullet {} // Note: the class contents are provided in the corresponding files