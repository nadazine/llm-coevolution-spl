package jab;

import jab.module.SelectEnemy;
import jab.module.Movement;
import jab.movement.BasicWallsMovement;

public class ModuleBot extends Module {
    	SelectEnemy selectEnemy;
    	Movement movement = new BasicWallsMovement(this);

    public ModuleBot() {}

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
    }
}