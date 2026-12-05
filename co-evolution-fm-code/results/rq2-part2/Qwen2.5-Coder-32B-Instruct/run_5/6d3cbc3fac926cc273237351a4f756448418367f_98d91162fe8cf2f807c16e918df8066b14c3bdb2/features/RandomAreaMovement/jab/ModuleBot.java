package jab;
import jab.module.BotInfo;
import jab.movement.RandomAreaMovement;
public class ModuleBot extends Module {
    Movement movement = new RandomAreaMovement(this);
}