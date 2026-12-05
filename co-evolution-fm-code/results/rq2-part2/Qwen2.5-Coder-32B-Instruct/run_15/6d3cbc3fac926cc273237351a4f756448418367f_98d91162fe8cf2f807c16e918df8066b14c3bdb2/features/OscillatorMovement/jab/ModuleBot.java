package jab;
import robocode.AdvancedRobot;
import jab.movement.OscillatorMovement;

public class ModuleBot extends Module {
    private OscillatorMovement movement;

    public ModuleBot() {
        super();
        movement = new OscillatorMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}