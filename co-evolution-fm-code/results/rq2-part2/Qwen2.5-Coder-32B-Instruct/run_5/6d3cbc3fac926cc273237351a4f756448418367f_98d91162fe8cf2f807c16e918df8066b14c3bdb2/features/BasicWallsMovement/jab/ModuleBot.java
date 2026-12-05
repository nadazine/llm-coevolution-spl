package jab;
import jab.module.BotInfo;
import jab.movement.BasicWallsMovement;
public class ModuleBot extends Module {
    Movement movement = new BasicWallsMovement(this);
}