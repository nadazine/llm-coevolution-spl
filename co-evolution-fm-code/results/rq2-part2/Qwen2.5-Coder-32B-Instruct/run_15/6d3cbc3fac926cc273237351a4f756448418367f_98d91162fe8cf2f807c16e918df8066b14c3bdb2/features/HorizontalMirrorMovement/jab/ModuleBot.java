package jab;
import robocode.AdvancedRobot;
import jab.movement.HorizontalMirrorMovement;

public class ModuleBot extends Module {
    private HorizontalMirrorMovement movement;

    public ModuleBot() {
        super();
        movement = new HorizontalMirrorMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}