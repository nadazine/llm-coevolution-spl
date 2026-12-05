package jab;
import jab.module.BotInfo;
import jab.movement.DistancingMovement;
public class ModuleBot extends Module {
    Movement movement = new DistancingMovement(this);
}