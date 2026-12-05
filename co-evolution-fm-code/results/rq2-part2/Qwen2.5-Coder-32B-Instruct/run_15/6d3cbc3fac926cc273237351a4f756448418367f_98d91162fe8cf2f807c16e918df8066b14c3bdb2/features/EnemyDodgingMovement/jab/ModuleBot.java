package jab;
import robocode.AdvancedRobot;
import jab.movement.EnemyDodgingMovement;

public class ModuleBot extends Module {
    private EnemyDodgingMovement movement;

    public ModuleBot() {
        super();
        movement = new EnemyDodgingMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }
}