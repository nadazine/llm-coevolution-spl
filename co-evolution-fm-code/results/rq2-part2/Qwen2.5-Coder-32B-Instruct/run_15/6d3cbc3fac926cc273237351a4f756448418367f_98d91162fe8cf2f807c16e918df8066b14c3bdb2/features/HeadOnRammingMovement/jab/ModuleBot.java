package jab;
import robocode.AdvancedRobot;
import jab.movement.HeadOnRammingMovement;

public class ModuleBot extends Module {
    private HeadOnRammingMovement movement;

    public ModuleBot() {
        super();
        movement = new HeadOnRammingMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}