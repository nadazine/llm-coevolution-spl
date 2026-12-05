package jab;
import robocode.AdvancedRobot;
import jab.movement.RandomAreaMovement;

public class ModuleBot extends Module {
    private RandomAreaMovement movement;

    public ModuleBot() {
        super();
        movement = new RandomAreaMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}