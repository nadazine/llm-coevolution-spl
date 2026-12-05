package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement selectedMovement = new KeyboardMovement(this);
    Gun selectedGun = new MaximumPowerGun(this);

    @Override
    public void init() {
        super.init();
    }
}