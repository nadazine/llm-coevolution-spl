package jab;

import jab.gun.CeaseFireGun;
import jab.gun.MaximumPowerGun;
import jab.gun.MouseClickGun;
import jab.movement.KeyboardMovement;
import jab.movement.NoMovement;
import jab.radar.MouseRadar;
import jab.radar.SpinningRadar;
import jab.selectEnemy.ClosestSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;
import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.MouseTargeting;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Gun selectedGun;
    Movement selectedMovement;
    Radar selectedRadar;
    Targeting selectedTargeting;

    public ModuleBot() {
        super();
        switch (selectedFeatureFor("SelectEnemy")) {
            case "ClosestSelectEnemy":
                selectedSelectEnemy = new ClosestSelectEnemy(this);
                break;
            case "StrongestSelectEnemy":
                selectedSelectEnemy = new StrongestSelectEnemy(this);
                break;
            case "WeakestSelectEnemy":
                selectedSelectEnemy = new WeakestSelectEnemy(this);
                break;
        }

        switch (selectedFeatureFor("Gun")) {
            case "CeaseFireGun":
                selectedGun = new CeaseFireGun(this);
                break;
            case "MaximumPowerGun":
                selectedGun = new MaximumPowerGun(this);
                break;
            case "MouseClickGun":
                selectedGun = new MouseClickGun(this);
                break;
        }

        switch (selectedFeatureFor("Movement")) {
            case "KeyboardMovement":
                selectedMovement = new KeyboardMovement(this);
                break;
            case "NoMovement":
                selectedMovement = new NoMovement(this);
                break;
        }

        switch (selectedFeatureFor("Targeting")) {
            case "HeadOnTargeting":
                selectedTargeting = new HeadOnTargeting(this);
                break;
            case "LinearTargeting":
                selectedTargeting = new LinearTargeting(this);
                break;
            case "MouseTargeting":
                selectedTargeting = new MouseTargeting(this);
                break;
        }
    }
}