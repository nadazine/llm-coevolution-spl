package jab;
import robocode.AdvancedRobot;
import jab.movement.MinimumRiskMovement;

public class ModuleBot extends Module {
    private MinimumRiskMovement movement;

    public ModuleBot() {
        super();
        movement = new MinimumRiskMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}