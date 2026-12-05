package jab;

import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Movement;
import jab.module.Gun;
import jab.selectEnemy.ClosestSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;
import jab.gun.MaximumPowerGun;
import jab.gun.NoFireGun;
import jab.gun.MouseClickGun;
import jab.gun.CeaseFireGun;
import jab.movement.QuietMovement;
import jab.movement.KeyboardMovement;
import jab.movement.NoMovement;

public class ModuleBot extends Module {

  private SelectEnemy selectedSelectEnemy;
  private Movement selectedMovement;
  private Gun selectedGun;

  public ModuleBot() {
    if (featureSelected("ClosestSelectEnemy")) {
      selectedSelectEnemy = new ClosestSelectEnemy(this);
    } else if (featureSelected("StrongestSelectEnemy")) {
      selectedSelectEnemy = new StrongestSelectEnemy(this);
    } else if (featureSelected("WeakestSelectEnemy")) {
      selectedSelectEnemy = new WeakestSelectEnemy(this);
    }

    if (featureSelected("QuietMovement")) {
      selectedMovement = new QuietMovement(this);
    } else if (featureSelected("KeyboardMovement")) {
      selectedMovement = new KeyboardMovement(this);
    } else if (featureSelected("NoMovement")) {
      selectedMovement = new NoMovement(this);
    }

    if (featureSelected("MaximumPowerGun")) {
      selectedGun = new MaximumPowerGun(this);
    } else if (featureSelected("NoFireGun")) {
      selectedGun = new NoFireGun(this);
    } else if (featureSelected("MouseClickGun")) {
      selectedGun = new MouseClickGun(this);
    } else if (featureSelected("CeaseFireGun")) {
      selectedGun = new CeaseFireGun(this);
    }
  }

  private boolean featureSelected(String featureName) {
    // This method should be implemented to check if a feature is selected in the current configuration
    return false;
  }

}