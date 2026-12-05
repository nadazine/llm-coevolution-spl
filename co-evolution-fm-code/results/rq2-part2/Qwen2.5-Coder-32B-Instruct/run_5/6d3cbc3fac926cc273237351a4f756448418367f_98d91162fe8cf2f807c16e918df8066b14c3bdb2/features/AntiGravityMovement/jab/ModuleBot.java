package jab;
import jab.module.BotInfo;
import jab.movement.AntiGravityMovement;
public class ModuleBot extends Module {
    Movement movement = new AntiGravityMovement(this);
}