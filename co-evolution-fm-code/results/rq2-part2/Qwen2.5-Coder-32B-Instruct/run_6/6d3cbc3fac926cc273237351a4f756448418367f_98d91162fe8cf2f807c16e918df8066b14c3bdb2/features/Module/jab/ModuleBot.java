package jab;

import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {

    Movement selectedMovement;
    // Select a specific movement strategy below
    // Example: selectedMovement = new BasicWallsMovement(this);
    // Commented out to maintain existing behavior
    // selectedMovement = new WallsMovementWithWallSmoothing(this);
    // selectedMovement = new BasicRandomMovement(this);
    // selectedMovement = new TimeBasedRandomMovement(this);
    // selectedMovement = new RandomAreaMovement(this);
    // selectedMovement = new HeadOnRammingMovement(this);
    // selectedMovement = new LinearRammingMovement(this);
    // selectedMovement = new CircularRammingMovement(this);
    // selectedMovement = new OscillatorMovement(this);
    // selectedMovement = new NoMovement(this);
    // selectedMovement = new ButterflyMovement(this);
    // selectedMovement = new PerpendicularMirrorMovement(this);
    // selectedMovement = new PointReflectionMirrorMovement(this);
    // selectedMovement = new RelativeMirrorMovement(this);
    // selectedMovement = new HorizontalMirrorMovement(this);
    // selectedMovement = new VerticalMirrorMovement(this);
    // selectedMovement = new BasicPerpendicularMovement(this);
    // selectedMovement = new PerpendicularMovement(this);
    // selectedMovement = new AntiGravityMovement(this);
    // selectedMovement = new StopAndGoMovement(this);
    // selectedMovement = new EnemyDodgingMovement(this);
    // selectedMovement = new CornerMovement(this);
    // selectedMovement = new MinimumRiskMovement(this);
    // selectedMovement = new RaikoMovement(this);
    // selectedMovement = new DistancingMovement(this);
    selectedMovement = new KeyboardMovement(this);

    @Override
    public void run() {
        while (true) {
            selectedMovement.move();
            execute();
        }
    }
}