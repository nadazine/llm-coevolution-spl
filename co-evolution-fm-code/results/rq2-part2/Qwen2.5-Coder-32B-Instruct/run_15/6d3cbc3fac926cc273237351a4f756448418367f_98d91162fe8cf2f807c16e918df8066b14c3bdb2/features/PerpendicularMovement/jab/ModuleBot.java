package jab;
import robocode.AdvancedRobot;
import jab.movement.PerpendicularMovement;

public class ModuleBot extends Module {
    private PerpendicularMovement movement;

    public ModuleBot() {
        super();
        movement = new PerpendicularMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}