package jab;

public class ModuleBot extends Module {
    Movement movement = new BasicPerpendicularMovement(this);
    SelectEnemy selectEnemy = new RandomSelectEnemy(this);
    Targeting targeting = new BasicPerpendicularTargeting(this);
    Gun gun = new MaximumPowerGun(this);
}