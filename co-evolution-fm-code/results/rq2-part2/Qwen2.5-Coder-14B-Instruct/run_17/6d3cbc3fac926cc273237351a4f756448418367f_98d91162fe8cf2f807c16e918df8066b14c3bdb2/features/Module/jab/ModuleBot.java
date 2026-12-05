package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.ModuleBot;
import jab.module.Part;
import jab.movement.BasicWallsMovement;
import jab.movement.BasicPerpendicularMovement;
import jab.movement.BasicRandomMovement;
import jab.movement.BasicWallsMovement;
import jab.movement.CircularRammingMovement;
import jab.movement.DistancingMovement;
import jab.movement.EnemyDodgingMovement;
import jab.movement.HeadOnRammingMovement;
import jab.movement.HorizontalMirrorMovement;
import jab.movement.KeyboardMovement;
import jab.movement.LinearRammingMovement;
import jab.movement.MinimunRiskMovement;
import jab.movement.NoMovement;
import jab.movement.OscillatorMovement;
import jab.movement.PerpendicularMovement;
import jab.movement.PerpendicularMirrorMovement;
import jab.movement.PointReflectionMirrorMovement;
import jab.movement.RandomAreaMovement;
import jab.movement.TimeBasedRandomMovement;
import jab.movement.VerticalMirrorMovement;
import jab.movement.WallsMovementWithWallSmoothing;

public class ModuleBot extends Module {

    private Part movementPart;
    private Part targetingPart;
    private Part selectEnemyPart;

    public ModuleBot() {
        // Add the new movement options to the constructor
        movementPart = new NoMovement(this);

        // Initialize other parts similarly
        targetingPart = new NoTargeting(this);
        selectEnemyPart = new LastScannedSelectEnemy(this);
    }

    public void setMovementPart(Part movementPart) {
        this.movementPart = movementPart;
    }

    public void setTargetingPart(Part targetingPart) {
        this.targetingPart = targetingPart;
    }

    public void setSelectEnemyPart(Part selectEnemyPart) {
        this.selectEnemyPart = selectEnemyPart;
    }

    public void move() {
        if (movementPart != null) {
            movementPart.move();
        }
    }
    
    public void selectEnemy() {
        if (selectEnemyPart != null) {
            selectEnemyPart.select();
        }
    }
    
    public void target() {
        if (targetingPart != null) {
            targetingPart.target();
        }
    }

}