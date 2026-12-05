package jab;

import jab.movement.MinimumRiskMovement;

public class ModuleBot extends Module {
	Movement selectedMovement = new MinimumRiskMovement(this);
}
