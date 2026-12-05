package jab;
import jab.module.BotInfo;
import jab.movement.BasicPerpendicularMovement;
public class ModuleBot extends Module {
    Movement movement = new BasicPerpendicularMovement(this);
}