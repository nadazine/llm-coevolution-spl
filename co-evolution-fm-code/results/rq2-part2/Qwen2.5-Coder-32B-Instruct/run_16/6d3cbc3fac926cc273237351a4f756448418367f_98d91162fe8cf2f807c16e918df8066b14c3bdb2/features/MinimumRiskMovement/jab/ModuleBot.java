package jab;
import jab.movement.MinimumRiskMovement;
public class ModuleBot extends Module {
    MinimumRiskMovement movement = new MinimumRiskMovement(this);
}