package jab;
import jab.movement.WallsMovementWithWallSmoothing;
public class ModuleBot extends Module {
    WallsMovementWithWallSmoothing movement = new WallsMovementWithWallSmoothing(this);
}