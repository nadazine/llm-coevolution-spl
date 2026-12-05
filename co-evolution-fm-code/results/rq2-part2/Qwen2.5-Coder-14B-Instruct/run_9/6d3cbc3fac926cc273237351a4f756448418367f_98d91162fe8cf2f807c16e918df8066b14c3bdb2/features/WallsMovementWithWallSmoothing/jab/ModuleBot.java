package jab;

public class ModuleBot extends Module {
    Movement movement = new WallsMovementWithWallSmoothing(this);
}