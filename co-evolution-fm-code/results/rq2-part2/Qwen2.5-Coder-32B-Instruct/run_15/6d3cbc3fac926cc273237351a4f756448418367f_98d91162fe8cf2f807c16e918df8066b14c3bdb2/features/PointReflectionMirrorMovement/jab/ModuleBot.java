package jab;
import robocode.AdvancedRobot;
import jab.movement.PointReflectionMirrorMovement;

public class ModuleBot extends Module {
    private PointReflectionMirrorMovement movement;

    public ModuleBot() {
        super();
        movement = new PointReflectionMirrorMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}