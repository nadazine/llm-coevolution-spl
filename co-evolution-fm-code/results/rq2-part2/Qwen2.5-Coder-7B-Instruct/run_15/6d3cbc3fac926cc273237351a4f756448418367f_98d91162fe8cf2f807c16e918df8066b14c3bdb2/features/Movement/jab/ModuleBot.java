package jab;

public class ModuleBot extends Module {
    // Movement features
    BasicWallsMovement basicWallsMovement;
    WallsMovementWithWallSmoothing wallsMovementWithWallSmoothing;
    BasicRandomMovement basicRandomMovement;
    TimeBasedRandomMovement timeBasedRandomMovement;
    RandomAreaMovement randomAreaMovement;
    HeadOnRammingMovement headOnRammingMovement;
    LinearRammingMovement linearRammingMovement;
    CircularRammingMovement circularRammingMovement;
    OscillatorMovement oscillatorMovement;
    NoMovement noMovement;
    ButterflyMovement butterflyMovement;
    PerpendicularMirrorMovement perpendicularMirrorMovement;
    PointReflectionMirrorMovement pointReflectionMirrorMovement;
    RelativeMirrorMovement relativeMirrorMovement;
    HorizontalMirrorMovement horizontalMirrorMovement;
    VerticalMirrorMovement verticalMirrorMovement;
    BasicPerpendicularMovement basicPerpendicularMovement;
    PerpendicularMovement perpendicularMovement;
    AntiGravityMovement antiGravityMovement;
    StopAndGoMovement stopAndGoMovement;
    EnemyDodgingMovement enemyDodgingMovement;
    CornerMovement cornerMovement;
    MinimumRiskMovement minimumRiskMovement;
    RaikoMovement raikoMovement;
    DistancingMovement distancingMovement;
    KeyboardMovement keyboardMovement;

    public ModuleBot() {
        // Initialize all movement features
        this.basicWallsMovement = new BasicWallsMovement(this);
        this.wallsMovementWithWallSmoothing = new WallsMovementWithWallSmoothing(this);
        this.basicRandomMovement = new BasicRandomMovement(this);
        this.timeBasedRandomMovement = new TimeBasedRandomMovement(this);
        this.randomAreaMovement = new RandomAreaMovement(this);
        this.headOnRammingMovement = new HeadOnRammingMovement(this);
        this.linearRammingMovement = new LinearRammingMovement(this);
        this.circularRammingMovement = new CircularRammingMovement(this);
        this.oscillatorMovement = new OscillatorMovement(this);
        this.noMovement = new NoMovement(this);
        this.butterflyMovement = new ButterflyMovement(this);
        this.perpendicularMirrorMovement = new PerpendicularMirrorMovement(this);
        this.pointReflectionMirrorMovement = new PointReflectionMirrorMovement(this);
        this.relativeMirrorMovement = new RelativeMirrorMovement(this);
        this.horizontalMirrorMovement = new HorizontalMirrorMovement(this);
        this.verticalMirrorMovement = new VerticalMirrorMovement(this);
        this.basicPerpendicularMovement = new BasicPerpendicularMovement(this);
        this.perpendicularMovement = new PerpendicularMovement(this);
        this.antiGravityMovement = new AntiGravityMovement(this);
        this.stopAndGoMovement = new StopAndGoMovement(this);
        this.enemyDodgingMovement = new EnemyDodgingMovement(this);
        this.cornerMovement = new CornerMovement(this);
        this.minimumRiskMovement = new MinimumRiskMovement(this);
        this.raikoMovement = new RaikoMovement(this);
        this.distancingMovement = new DistancingMovement(this);
        this.keyboardMovement = new KeyboardMovement(this);
    }
}