package jab;
import robocode.AdvancedRobot;
import jab.movement.AntiGravityMovement;

public class ModuleBot extends Module {
    private AntiGravityMovement movement;

    public ModuleBot() {
        super();
        movement = new AntiGravityMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}