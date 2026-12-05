package jab;

import jab.module.Module;
import jab.movement.NoMovement;
import jab.movement.KeyboardMovement;
import jab.gun.MaximumPowerGun;
import jab.gun.CeaseFireGun;
import jab.gun.MouseClickGun;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        if (getFeature('Movement') == 'NoMovement') {
            setMovement(new NoMovement(this));
        } else if (getFeature('Movement') == 'KeyboardMovement') {
            setMovement(new KeyboardMovement(this));
        }

        if (getFeature('Gun') == 'MaximumPowerGun') {
            setGun(new MaximumPowerGun(this));
        } else if (getFeature('Gun') == 'CeaseFireGun') {
            setGun(new CeaseFireGun(this));
        } else if (getFeature('Gun') == 'MouseClickGun') {
            setGun(new MouseClickGun(this));
        }
    }

}