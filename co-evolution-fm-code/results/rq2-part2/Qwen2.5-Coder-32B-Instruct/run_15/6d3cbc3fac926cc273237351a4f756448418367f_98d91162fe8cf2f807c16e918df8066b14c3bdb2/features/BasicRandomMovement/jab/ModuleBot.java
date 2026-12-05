package jab;
import robocode.AdvancedRobot;
import jab.movement.BasicRandomMovement;

public class ModuleBot extends Module {
    private BasicRandomMovement movement;

    public ModuleBot() {
        super();
        movement = new BasicRandomMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}