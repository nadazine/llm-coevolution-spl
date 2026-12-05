package jab;

import jab.module.Movement;
import jab.movement.NoMovement;
import jab.movement.KeyboardMovement;
import jab.movement.BasicWallsMovement;
import jab.movement.WallsMovementWithWallSmoothing;
import jab.movement.BasicRandomMovement;
import jab.movement.TimeBasedRandomMovement;
import jab.movement.RandomAreaMovement;
import jab.movement.HeadOnRammingMovement;
import jab.movement.LinearRammingMovement;
import jab.movement.CircularRammingMovement;
import jab.movement.OscillatorMovement;
import jab.movement.ButterflyMovement;
import jab.movement.PerpendicularMirrorMovement;
import jab.movement.PointReflectionMirrorMovement;
import jab.movement.RelativeMirrorMovement;
import jab.movement.HorizontalMirrorMovement;
import jab.movement.VerticalMirrorMovement;
import jab.movement.BasicPerpendicularMovement;
import jab.movement.PerpendicularMovement;
import jab.movement.AntiGravityMovement;
import jab.movement.StopAndGoMovement;
import jab.movement.EnemyDodgingMovement;
import jab.movement.CornerMovement;
import jab.movement.MinimumRiskMovement;
import jab.movement.RaikoMovement;
import jab.movement.DistancingMovement;

public class ModuleBot extends Module {
    Movement selectedMovement;

    public ModuleBot() {
        // Default to NoMovement, but this could be set based on a feature selection
        selectedMovement = new NoMovement(this);
    }

    public void setMovement(Movement movement) {
        selectedMovement = movement;
    }

    public void move() {
        selectedMovement.move();
    }
}