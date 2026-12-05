package jab;
import jab.module.BotInfo;
import jab.movement.MinimumRiskMovement;
public class ModuleBot extends Module {
    Movement movement = new MinimumRiskMovement(this);
}