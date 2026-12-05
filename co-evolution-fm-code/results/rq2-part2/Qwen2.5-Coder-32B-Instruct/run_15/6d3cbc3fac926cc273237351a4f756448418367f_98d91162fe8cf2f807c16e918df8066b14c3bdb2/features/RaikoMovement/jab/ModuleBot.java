package jab;
import robocode.AdvancedRobot;
import jab.movement.RaikoMovement;

public class ModuleBot extends Module {
    private RaikoMovement movement;

    public ModuleBot() {
        super();
        movement = new RaikoMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}