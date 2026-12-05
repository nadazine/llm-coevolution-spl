package jab;
import jab.module.BotInfo;
import jab.movement.TimeBasedRandomMovement;
public class ModuleBot extends Module {
    Movement movement = new TimeBasedRandomMovement(this);
}