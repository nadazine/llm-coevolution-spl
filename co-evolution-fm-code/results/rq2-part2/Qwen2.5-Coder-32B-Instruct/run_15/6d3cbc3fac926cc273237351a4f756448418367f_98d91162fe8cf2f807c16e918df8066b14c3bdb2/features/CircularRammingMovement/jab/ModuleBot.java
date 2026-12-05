package jab;
import robocode.AdvancedRobot;
import jab.movement.CircularRammingMovement;

public class ModuleBot extends Module {
    private CircularRammingMovement movement;

    public ModuleBot() {
        super();
        movement = new CircularRammingMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}