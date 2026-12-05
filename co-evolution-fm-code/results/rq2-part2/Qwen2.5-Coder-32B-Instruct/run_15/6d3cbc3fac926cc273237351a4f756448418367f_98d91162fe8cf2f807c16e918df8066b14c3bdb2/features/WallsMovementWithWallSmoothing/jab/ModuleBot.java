package jab;
import robocode.AdvancedRobot;
import jab.movement.WallsMovementWithWallSmoothing;

public class ModuleBot extends Module {
    private WallsMovementWithWallSmoothing movement;

    public ModuleBot() {
        super();
        movement = new WallsMovementWithWallSmoothing(this);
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