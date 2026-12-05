package jab;
import robocode.AdvancedRobot;
import jab.movement.LinearRammingMovement;

public class ModuleBot extends Module {
    private LinearRammingMovement movement;

    public ModuleBot() {
        super();
        movement = new LinearRammingMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}