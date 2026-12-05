package jab;

public class ModuleBot extends Module {
    Movement chosenMovement = new WallsMovementWithWallSmoothing(this);
}