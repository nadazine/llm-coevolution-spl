package jab;
import robocode.AdvancedRobot;
import jab.movement.BasicPerpendicularMovement;

public class ModuleBot extends Module {
    private BasicPerpendicularMovement movement;

    public ModuleBot() {
        super();
        movement = new BasicPerpendicularMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}