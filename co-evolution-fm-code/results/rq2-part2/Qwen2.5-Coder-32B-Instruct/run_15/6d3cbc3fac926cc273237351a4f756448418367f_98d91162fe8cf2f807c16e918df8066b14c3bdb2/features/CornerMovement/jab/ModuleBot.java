package jab;
import robocode.AdvancedRobot;
import jab.movement.CornerMovement;

public class ModuleBot extends Module {
    private CornerMovement movement;

    public ModuleBot() {
        super();
        movement = new CornerMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}