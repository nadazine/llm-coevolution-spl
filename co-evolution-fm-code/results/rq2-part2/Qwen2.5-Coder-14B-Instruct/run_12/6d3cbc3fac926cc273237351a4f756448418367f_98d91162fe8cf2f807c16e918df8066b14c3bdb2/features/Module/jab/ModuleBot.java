package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    Movement movement;

    public ModuleBot() {
        if (hasFeature("BasicWallsMovement")) {
            movement = new BasicWallsMovement(this);
        } else if (hasFeature("WallsMovementWithWallSmoothing")) {
            movement = new WallsMovementWithWallSmoothing(this);
        } else if (hasFeature("BasicRandomMovement")) {
            movement = new BasicRandomMovement(this);
        } else if (hasFeature("TimeBasedRandomMovement")) {
            movement = new TimeBasedRandomMovement(this);
        } else if (hasFeature("RandomAreaMovement")) {
            movement = new RandomAreaMovement(this);
        } else if (hasFeature("HeadOnRammingMovement")) {
            movement = new HeadOnRammingMovement(this);
        } else if (hasFeature("LinearRammingMovement")) {
            movement = new LinearRammingMovement(this);
        } else if (hasFeature("CircularRammingMovement")) {
            movement = new CircularRammingMovement(this);
        } else if (hasFeature("OscillatorMovement")) {
            movement = new OscillatorMovement(this);
        } else if (hasFeature("ButterflyMovement")) {
            movement = new ButterflyMovement(this);
        } else if (hasFeature("PerpendicularMirrorMovement")) {
            movement = new PerpendicularMirrorMovement(this);
        } else if (hasFeature("PointReflectionMirrorMovement")) {
            movement = new PointReflectionMirrorMovement(this);
        } else if (hasFeature("RelativeMirrorMovement")) {
            movement = new RelativeMirrorMovement(this);
        } else if (hasFeature("HorizontalMirrorMovement")) {
            movement = new HorizontalMirrorMovement(this);
        } else if (hasFeature("VerticalMirrorMovement")) {
            movement = new VerticalMirrorMovement(this);
        } else if (hasFeature("BasicPerpendicularMovement")) {
            movement = new BasicPerpendicularMovement(this);
        } else if (hasFeature("PerpendicularMovement")) {
            movement = new PerpendicularMovement(this);
        } else if (hasFeature("AntiGravityMovement")) {
            movement = new AntiGravityMovement(this);
        } else if (hasFeature("StopAndGoMovement")) {
            movement = new StopAndGoMovement(this);
        } else if (hasFeature("EnemyDodgingMovement")) {
            movement = new EnemyDodgingMovement(this);
        } else if (hasFeature("CornerMovement")) {
            movement = new CornerMovement(this);
        } else if (hasFeature("MinimumRiskMovement")) {
            movement = new MinimumRiskMovement(this);
        } else if (hasFeature("RaikoMovement")) {
            movement = new RaikoMovement(this);
        } else if (hasFeature("DistancingMovement")) {
            movement = new DistancingMovement(this);
        } else {
            movement = new KeyboardMovement(this);
        }

        // ... existing code
    }
}