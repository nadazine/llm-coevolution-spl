package jab;
import jab.module.BotInfo;
import jab.movement.BasicRandomMovement;
public class ModuleBot extends Module {
    Movement movement = new BasicRandomMovement(this);
}