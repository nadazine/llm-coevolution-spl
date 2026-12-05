package jab;
import jab.movement.TimeBasedRandomMovement;
public class ModuleBot extends Module {
    TimeBasedRandomMovement movement = new TimeBasedRandomMovement(this);
}