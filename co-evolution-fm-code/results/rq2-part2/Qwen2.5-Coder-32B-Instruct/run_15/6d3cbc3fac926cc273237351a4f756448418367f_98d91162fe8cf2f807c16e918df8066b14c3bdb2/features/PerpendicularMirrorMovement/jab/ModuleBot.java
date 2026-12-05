package jab;
import robocode.AdvancedRobot;
import jab.movement.PerpendicularMirrorMovement;

public class ModuleBot extends Module {
    private PerpendicularMirrorMovement movement;

    public ModuleBot() {
        super();
        movement = new PerpendicularMirrorMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}