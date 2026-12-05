package jab;

import jab.module.SelectEnemy;
import jab.module.Movement;

public class ModuleBot extends Module {
    	SelectEnemy selectEnemy;
    	Movement movement;
    	public ModuleBot() {}

    	public void setMovement(Movement movement) {
        		this.movement = movement;
    	}

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectEnemy = selectEnemy;
    }

    @Override
    public void run() {
        initializeModule();
        while (true) {
            movement.move();
            execute();
        }
    }

    protected void initializeModule() {
        setSelectEnemy(new LastScannedSelectEnemy(this));
        setMovement(new KeyboardMovement(this));
        // Example: setMovement(new BasicWallsMovement(this));
    }
}