package jab;
import robocode.AdvancedRobot;
import jab.movement.ButterflyMovement;

public class ModuleBot extends Module {
    private ButterflyMovement movement;

    public ModuleBot() {
        super();
        movement = new ButterflyMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}