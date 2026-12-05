package jab;

import jab.module.*;

public class ModuleBot extends Module {
    Radar selectedRadar;
    Targeting selectedTargeting;
    Movement selectedMovement;
    SelectEnemy selectedSelectEnemy;
    Gun selectedGun;

    public ModuleBot() {
        switch (properties.getProperty("radar")) {
            case "SpinningRadar":
                selectedRadar = new SpinningRadar(this);
                break;
            case "MouseRadar":
                selectedRadar = new MouseRadar(this);
                break;
        }

        switch (properties.getProperty("targeting")) {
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

        switch (properties.getProperty("movement")) {
            case "NoMovement":
                selectedMovement = new NoMovement(this);
                break;
            case "KeyboardMovement":
                selectedMovement = new KeyboardMovement(this);
                break;
        }

        switch (properties.getProperty("selectEnemy")) {
            case "WeakestSelectEnemy":
                selectedSelectEnemy = new WeakestSelectEnemy(this);
                break;
            case "StrongestSelectEnemy":
                selectedSelectEnemy = new StrongestSelectEnemy(this);
                break;
            case "ClosestSelectEnemy":
                selectedSelectEnemy = new ClosestSelectEnemy(this);
                break;
        }

        switch (properties.getProperty("gun")) {
            case "MaximumPowerGun":
                selectedGun = new MaximumPowerGun(this);
                break;
            case "CeaseFireGun":
                selectedGun = new CeaseFireGun(this);
                break;
            case "MouseClickGun":
                selectedGun = new MouseClickGun(this);
                break;
        }
    }

    @Override
    public void run() {
        while (true) {
            selectedRadar.scan();
            selectedTargeting.target();
            selectedMovement.move();
            selectedGun.fire();
            execute();
        }
    }

}