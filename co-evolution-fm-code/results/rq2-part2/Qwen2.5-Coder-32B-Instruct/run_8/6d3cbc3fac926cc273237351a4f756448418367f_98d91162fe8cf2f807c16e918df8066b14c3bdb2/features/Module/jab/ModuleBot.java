package jab;

import jab.module.Movement;
import jab.movement.BasicWallsMovement;
import jab.movement.WallsMovementWithWallSmoothing;
import jab.movement.BasicRandomMovement;
import jab.movement.TimeBasedRandomMovement;
import jab.movement.RandomAreaMovement;
import jab.movement.HeadOnRammingMovement;
import jab.movement.LinearRammingMovement;
import jab.movement.CircularRammingMovement;
import jab.movement.OscillatorMovement;
import jab.movement.NoMovement;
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
import jab.movement.KeyboardMovement;

public class ModuleBot extends Module {

    private Movement selectedMovement;
    private String movementType;

    public ModuleBot() {
        // Initialize with a default movement strategy
        this.movementType = "BasicWallsMovement";
        selectMovement();
    }

    public void setMovementType(String type) {
        this.movementType = type;
        selectMovement();
    }

    private void selectMovement() {
        switch (this.movementType) {
            case "BasicWallsMovement":
                selectedMovement = new BasicWallsMovement(this);
                break;
            case "WallsMovementWithWallSmoothing":
                selectedMovement = new WallsMovementWithWallSmoothing(this);
                break;
            case "BasicRandomMovement":
                selectedMovement = new BasicRandomMovement(this);
                break;
            case "TimeBasedRandomMovement":
                selectedMovement = new TimeBasedRandomMovement(this);
                break;
            case "RandomAreaMovement":
                selectedMovement = new RandomAreaMovement(this);
                break;
            case "HeadOnRammingMovement":
                selectedMovement = new HeadOnRammingMovement(this);
                break;
            case "LinearRammingMovement":
                selectedMovement = new LinearRammingMovement(this);
                break;
            case "CircularRammingMovement":
                selectedMovement = new CircularRammingMovement(this);
                break;
            case "OscillatorMovement":
                selectedMovement = new OscillatorMovement(this);
                break;
            case "NoMovement":
                selectedMovement = new NoMovement(this);
                break;
            case "ButterflyMovement":
                selectedMovement = new ButterflyMovement(this);
                break;
            case "PerpendicularMirrorMovement":
                selectedMovement = new PerpendicularMirrorMovement(this);
                break;
            case "PointReflectionMirrorMovement":
                selectedMovement = new PointReflectionMirrorMovement(this);
                break;
            case "RelativeMirrorMovement":
                selectedMovement = new RelativeMirrorMovement(this);
                break;
            case "HorizontalMirrorMovement":
                selectedMovement = new HorizontalMirrorMovement(this);
                break;
            case "VerticalMirrorMovement":
                selectedMovement = new VerticalMirrorMovement(this);
                break;
            case "BasicPerpendicularMovement":
                selectedMovement = new BasicPerpendicularMovement(this);
                break;
            case "PerpendicularMovement":
                selectedMovement = new PerpendicularMovement(this);
                break;
            case "AntiGravityMovement":
                selectedMovement = new AntiGravityMovement(this);
                break;
            case "StopAndGoMovement":
                selectedMovement = new StopAndGoMovement(this);
                break;
            case "EnemyDodgingMovement":
                selectedMovement = new EnemyDodgingMovement(this);
                break;
            case "CornerMovement":
                selectedMovement = new CornerMovement(this);
                break;
            case "MinimumRiskMovement":
                selectedMovement = new MinimumRiskMovement(this);
                break;
            case "RaikoMovement":
                selectedMovement = new RaikoMovement(this);
                break;
            case "DistancingMovement":
                selectedMovement = new DistancingMovement(this);
                break;
            case "KeyboardMovement":
                selectedMovement = new KeyboardMovement(this);
                break;
            default:
                selectedMovement = new NoMovement(this);
                break;
        }
    }

    @Override
    public void run() {
        while (true) {
            selectedMovement.move();
            execute();
        }
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        selectedMovement.onScannedRobot(e);
    }

    @Override
    public void onHitWall(robocode.HitWallEvent e) {
        selectedMovement.onHitWall(e);
    }
}