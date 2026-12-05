package jab;

public class ModuleBot extends Module {
    Movement movement = new NoMovement(this);
    SelectEnemy selectEnemy = new RandomSelectEnemy(this);
    Targeting targeting = new NoTargeting(this);
    Gun gun;
}