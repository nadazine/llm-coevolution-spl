package jab;
import jab.module.BotInfo;
import jab.movement.CornerMovement;
public class ModuleBot extends Module {
    Movement movement = new CornerMovement(this);
}