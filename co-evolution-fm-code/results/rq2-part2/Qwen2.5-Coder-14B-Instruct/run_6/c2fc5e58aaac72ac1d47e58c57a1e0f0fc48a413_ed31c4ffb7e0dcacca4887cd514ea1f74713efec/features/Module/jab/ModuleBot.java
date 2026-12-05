package jab;

import jab.module Movement;
import jab.module.GeOfCourseFireGun
gun;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);

    public void setMovement(Movement movement) {
        this.movement = movement;
    }

    public void setGun(Gun gun) {
        this.gun = gun;
    }

}