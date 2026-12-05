package jab;
import robocode.AdvancedRobot;
import jab.movement.TimeBasedRandomMovement;

public class ModuleBot extends Module {
    private TimeBasedRandomMovement movement;

    public ModuleBot() {
        super();
        movement = new TimeBasedRandomMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}