package jab;
import robocode.AdvancedRobot;
import jab.movement.StopAndGoMovement;

public class ModuleBot extends Module {
    private StopAndGoMovement movement;

    public ModuleBot() {
        super();
        movement = new StopAndGoMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}