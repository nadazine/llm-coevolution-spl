package jab;
import jab.module.BotInfo;
import jab.movement.StopAndGoMovement;
public class ModuleBot extends Module {
    Movement movement = new StopAndGoMovement(this);
}