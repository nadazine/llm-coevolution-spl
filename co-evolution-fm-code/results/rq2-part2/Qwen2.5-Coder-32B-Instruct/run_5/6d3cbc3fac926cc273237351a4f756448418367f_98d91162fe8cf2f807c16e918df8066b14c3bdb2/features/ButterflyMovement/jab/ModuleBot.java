package jab;
import jab.module.BotInfo;
import jab.movement.ButterflyMovement;
public class ModuleBot extends Module {
    Movement movement = new ButterflyMovement(this);
}