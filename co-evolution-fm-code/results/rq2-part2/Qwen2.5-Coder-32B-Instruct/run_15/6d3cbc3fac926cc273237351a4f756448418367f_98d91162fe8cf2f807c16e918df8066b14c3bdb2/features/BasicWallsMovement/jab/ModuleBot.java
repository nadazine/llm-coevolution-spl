package jab;
import robocode.AdvancedRobot;
import jab.movement.BasicWallsMovement;

public class ModuleBot extends Module {
    private BasicWallsMovement movement;

    public ModuleBot() {
        super();
        movement = new BasicWallsMovement(this);
    }

    public void run() {
        while (true) {
            movement.move();
            execute();
        }
    }

    public void onHitWall(HitWallEvent event) {
        movement.onHitWall(event);
    }
}