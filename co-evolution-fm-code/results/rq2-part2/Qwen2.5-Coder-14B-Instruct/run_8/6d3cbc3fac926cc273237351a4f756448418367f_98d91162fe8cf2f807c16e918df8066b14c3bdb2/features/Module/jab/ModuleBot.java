package jab;

import jab.module.*;

public class ModuleBot extends Module {
    Movement chosenMovement = new BasicWallsMovement(this); // Default movement

    public void run() {
        chosenMovement.move();
        // Other bot logic
    }
}