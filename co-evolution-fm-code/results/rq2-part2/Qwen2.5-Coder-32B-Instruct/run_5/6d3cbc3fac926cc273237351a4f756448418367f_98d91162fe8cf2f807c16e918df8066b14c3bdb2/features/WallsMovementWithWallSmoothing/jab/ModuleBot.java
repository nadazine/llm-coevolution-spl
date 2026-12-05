package jab;
import jab.module.BotInfo;
import jab.movement.WallsMovementWithWallSmoothing;
public class ModuleBot extends Module {
    Movement movement = new WallsMovementWithWallSmoothing(this);
}