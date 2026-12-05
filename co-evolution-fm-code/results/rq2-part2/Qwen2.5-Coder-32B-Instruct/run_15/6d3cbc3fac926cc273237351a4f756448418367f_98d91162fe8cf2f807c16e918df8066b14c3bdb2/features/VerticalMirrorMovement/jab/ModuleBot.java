package jab;
import robocode.AdvancedRobot;
import jab.movement.VerticalMirrorMovement;

public class ModuleBot extends Module {
    private VerticalMirrorMovement movement;

    public ModuleBot() {
        super();
        movement = new VerticalMirrorMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}