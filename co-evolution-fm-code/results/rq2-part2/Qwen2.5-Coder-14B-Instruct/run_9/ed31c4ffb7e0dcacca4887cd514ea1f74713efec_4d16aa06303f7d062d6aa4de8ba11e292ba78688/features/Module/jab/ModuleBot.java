package jab;

import jab.module.Module;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement selectedMovement = new KeyboardMovement(this);
    Targeting selectedTargeting = new LinearTargeting(this);
    Radar selectedRadar = new SpinningRadar(this);

    public void selectRadar(Radar radar) {
        this.selectedRadar = radar;
    }
}