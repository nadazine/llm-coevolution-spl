package jab;
import jab.module.BotInfo;
import jab.movement.LinearRammingMovement;
public class ModuleBot extends Module {
    Movement movement = new LinearRammingMovement(this);
}