package jab;
import jab.module.BotInfo;
import jab.movement.CircularRammingMovement;
public class ModuleBot extends Module {
    Movement movement = new CircularRammingMovement(this);
}