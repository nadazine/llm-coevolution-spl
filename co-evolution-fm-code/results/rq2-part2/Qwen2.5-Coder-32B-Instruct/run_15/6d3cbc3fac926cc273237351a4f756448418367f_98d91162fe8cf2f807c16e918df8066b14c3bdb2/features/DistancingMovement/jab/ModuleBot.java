package jab;
import robocode.AdvancedRobot;
import jab.movement.DistancingMovement;

public class ModuleBot extends Module {
    private DistancingMovement movement;

    public ModuleBot() {
        super();
        movement = new DistancingMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}