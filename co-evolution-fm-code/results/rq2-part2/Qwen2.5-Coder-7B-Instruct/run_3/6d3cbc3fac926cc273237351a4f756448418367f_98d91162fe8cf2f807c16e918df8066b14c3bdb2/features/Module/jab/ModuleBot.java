package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import jab.Movement;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Movement currentMovement;

    public ModuleBot() {
        this.selectedSelectEnemy = new LastScannedSelectEnemy(this);
        // Initialize current movement to NoMovement by default
        this.currentMovement = new NoMovement(this);
    }

    public void selectEnemies() {
        selectedSelectEnemy.select();
    }

    public void move() {
        currentMovement.move();
    }
}

// New Concrete SelectEnemy Classes
import jab.Movement;
class NoMovement extends Movement {
    public NoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        // Logic to select enemies without any movement consideration
    }
}

class KeyboardMovement extends Movement {
    public KeyboardMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Logic for keyboard movement
    }
}

// Add other specific movement classes here similarly

// New Concrete Movement Classes
import jab.ModuleBot;
class BasicWallsMovement extends Movement {
    public BasicWallsMovement(ModuleBot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Logic for basic walls movement
    }
}

// Add other specific movement classes here similarly