package jab;
import jab.module.BotInfo;
import jab.movement.RaikoMovement;
public class ModuleBot extends Module {
    Movement movement = new RaikoMovement(this);
}