package jab;

public class ModuleBot extends Module {
    Movement movement = new BasicWallsMovement(this);
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
}