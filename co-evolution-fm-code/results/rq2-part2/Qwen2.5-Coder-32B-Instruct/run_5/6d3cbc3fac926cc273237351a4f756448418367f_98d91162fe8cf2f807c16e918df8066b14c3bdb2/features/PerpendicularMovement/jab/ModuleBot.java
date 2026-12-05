package jab;
import jab.module.BotInfo;
import jab.movement.PerpendicularMovement;
public class ModuleBot extends Module {
    Movement movement = new PerpendicularMovement(this);
}