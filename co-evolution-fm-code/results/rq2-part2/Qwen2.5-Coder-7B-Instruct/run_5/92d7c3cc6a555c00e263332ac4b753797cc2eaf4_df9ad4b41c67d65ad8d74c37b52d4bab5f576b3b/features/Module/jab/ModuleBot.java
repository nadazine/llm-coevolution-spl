package jab;

public class ModuleBot extends Module {
    Targeting targeting = new NoTargeting(this);
    SelectEnemy selectEnemy = new LastScannedSelectEnemy(this);
    Movement movement = new NoMovement(this);
    Radar radar = new SpinningRadar(this);
    Gun gun = new NoGun(this);
}