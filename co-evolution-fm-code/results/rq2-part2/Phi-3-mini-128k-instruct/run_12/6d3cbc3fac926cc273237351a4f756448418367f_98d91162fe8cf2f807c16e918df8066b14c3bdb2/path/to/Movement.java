public interface Movement
{
    // Existing features
    BasicWallsMovement BasicWallsMovement();
    WallsMovementWithWallSmoothing WallsMovementWithWallSmoothing();
    BasicRandomMovement BasicRandomMovement();
    // Other features
    ButterflyMovement ButterflyMovement();
    PerpendicularMirrorMovement PerpendicularMirrorMovement();
    PointReflectionMirrorMovement PointReflectionMirrorMovement();
    RelativeMirrorMovement RelativeMirrorMovement();
    HorizontalMirrorMovement HorizontalMirrorMovement();
    VerticalMirrorMovement VerticalMirrorMovement();
    BasicPerpendicularMovement BasicPerpendicularMovement();
    PerpendicularMovement PerpendicularMovement();
    AntiGravityMovement AntiGravityMovement();
    StopAndGoMovement StopAndGoMovement();
    EnemyDodgingMovement EnemyDodgingMovement();
    CornerMovement CornerMovement();
    MinimumRiskMovement MinimumRiskMovement();
    RaikoMovement RaikoMovement();
    DistancingMovement DistancingMovement();
    KeyboardMovement KeyboardMovement();
    // Other features
}