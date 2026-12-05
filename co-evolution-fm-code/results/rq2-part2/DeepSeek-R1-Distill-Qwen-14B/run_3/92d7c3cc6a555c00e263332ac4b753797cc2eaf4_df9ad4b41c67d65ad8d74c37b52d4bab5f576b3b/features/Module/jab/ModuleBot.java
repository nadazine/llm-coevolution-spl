package jab;

public class ModuleBot extends Module {
    Movement movement = new AntiGravityMovement();
    Gun gun = new MaximumPowerGun();
    Radar radar = new FancyRadar();
    SelectEnemy selectEnemy = new ClosestSelectEnemy(this);
    Targeting targeting = new AreaTargeting();
}