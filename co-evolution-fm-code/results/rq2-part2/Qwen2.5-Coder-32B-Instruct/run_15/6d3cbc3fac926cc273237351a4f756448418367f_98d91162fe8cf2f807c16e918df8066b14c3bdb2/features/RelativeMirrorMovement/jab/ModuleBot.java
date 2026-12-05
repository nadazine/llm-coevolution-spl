package jab;
import robocode.AdvancedRobot;
import jab.movement.RelativeMirrorMovement;

public class ModuleBot extends Module {
    private RelativeMirrorMovement movement;

    public ModuleBot() {
        super();
        movement = new RelativeMirrorMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}