package jab;

import jab.selectEnemy.SelectEnemy;
import jab.targeting.Targeting;
import jab.movement.Movement;

public class ModuleBot {
    SelectEnemy selectedSelectEnemy;
    Targeting selectedTargeting;
    Movement selectedMovement;

    public ModuleBot() {
        selectedSelectEnemy = new ClosestSelectEnemy(this);
        selectedTargeting = new HeadOnTargeting();
        selectedMovement = new NoMovement();
    }

    public void selectEnemy() {
        selectedSelectEnemy.select();
    }

    public void target() {
        selectedTargeting.target();
    }

    public void move() {
        selectedMovement.move();
    }
}