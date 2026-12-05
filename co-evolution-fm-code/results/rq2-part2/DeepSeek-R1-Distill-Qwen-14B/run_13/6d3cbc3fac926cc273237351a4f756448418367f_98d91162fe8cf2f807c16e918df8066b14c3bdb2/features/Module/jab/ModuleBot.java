package jab;
import jab.movement.*;
public class ModuleBot extends Module {
    Movement movement;
    public ModuleBot() {
        movement = new Movement(this);
    }

    public void setMovement(String movementType) {
        switch(movementType) {
            case "BasicWallsMovement": movement = new BasicWallsMovement(this); break;
            case "WallsMovementWithWallSmoothing": movement = new WallsMovementWithWallSmoothing(this); break;
            case "BasicRandomMovement": movement = new BasicRandomMovement(this); break;
            case "TimeBasedRandomMovement": movement = new TimeBasedRandomMovement(this); break;
            case "RandomAreaMovement": movement = new RandomAreaMovement(this); break;
            case "HeadOnRammingMovement": movement = new HeadOnRammingMovement(this); break;
            case "LinearRammingMovement": movement = new LinearRammingMovement(this); break;
            case "CircularRammingMovement": movement = new CircularRammingMovement(this); break;
            case "OscillatorMovement": movement = new OscillatorMovement(this); break;
            case "ButterflyMovement": movement = new ButterflyMovement(this); break;
            case "PerpendicularMirrorMovement": movement = new PerpendicularMirrorMovement(this); break;
            case "PointReflectionMirrorMovement": movement = new PointReflectionMirrorMovement(this); break;
            case "RelativeMirrorMovement": movement = new RelativeMirrorMovement(this); break;
            case "HorizontalMirrorMovement": movement = new HorizontalMirrorMovement(this); break;
            case "VerticalMirrorMovement": movement = new VerticalMirrorMovement(this); break;
            case "BasicPerpendicularMovement": movement = new BasicPerpendicularMovement(this); break;
            case "PerpendicularMovement": movement = new PerpendicularMovement(this); break;
            case "AntiGravityMovement": movement = new AntiGravityMovement(this); break;
            case "StopAndGoMovement": movement = new StopAndGoMovement(this); break;
            case "EnemyDodgingMovement": movement = new EnemyDodgingMovement(this); break;
            case "CornerMovement": movement = new CornerMovement(this); break;
            case "MinimumRiskMovement": movement = new MinimumRiskMovement(this); break;
            case "RaikoMovement": movement = new RaikoMovement(this); break;
            case "DistancingMovement": movement = new DistancingMovement(this); break;
            case "NoMovement": movement = new NoMovement(this); break;
            case "KeyboardMovement": movement = new KeyboardMovement(this); break;
            default: movement = new NoMovement(this);
        }
    }

    public void move() {
        movement.move();
    }
}