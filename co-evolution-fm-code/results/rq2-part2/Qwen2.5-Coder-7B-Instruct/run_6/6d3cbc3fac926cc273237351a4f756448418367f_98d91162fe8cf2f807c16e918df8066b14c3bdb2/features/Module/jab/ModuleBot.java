package jab;

import movement.Movement;

public class ModuleBot {
    Movement movement;
    SelectEnemy selectEnemy;

    public ModuleBot() {
        this.movement = new NoMovement();
        this.selectEnemy = new LastScannedSelectEnemy(this);
    }

    public void setMovement(Movement movement) {
        this.movement = movement;
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectEnemy = selectEnemy;
    }

    public void update() {
        movement.move(this);
        selectEnemy.select();
    }
}