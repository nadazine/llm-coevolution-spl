package jab.module;

import jab.gun.*;
import jab.movement.*;
import jab.selectEnemy.*;
import jab.targeting.*;

public class Module {
    SelectEnemy selectedSelectEnemy;
    Targeting targeting;
    Movement movement;
    SelectEnem select;
    Gun gun;

    public Module() {
        selectedSelectEnemy = new WeakestSelectEnemySelect(this);
        targeting = new HeadOnTargeting(this);
        movement = new NoMovement();
        select = new ClosestSelectEnemy(this);
        gun = new CeaseFireGun();
    }

    public void initialize() {
        selectedSelectEnemy.select();
        targeting.target();
        movement.move();
        select.select();
        gun.fire();
    }
}