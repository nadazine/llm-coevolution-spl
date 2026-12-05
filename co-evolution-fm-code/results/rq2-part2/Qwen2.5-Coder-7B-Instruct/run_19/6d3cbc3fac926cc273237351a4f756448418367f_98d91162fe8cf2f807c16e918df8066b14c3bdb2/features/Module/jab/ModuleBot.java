package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.movement.*;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this);
    Radar radars[] = new Radar[4];
    Targeting targetingMethods[] = new Targeting[3];
    Movement movementMethods[] = new Movement[26];

    public ModuleBot() {
        //Initialize movementMethods array
        movementMethods[0] = new BasicWallsMovement(new BotInfo());
        movementMethods[1] = new WallsMovementWithWallSmoothing(new BotInfo());
        movementMethods[2] = new BasicRandomMovement(new BotInfo());
        movementMethods[3] = new TimeBasedRandomMovement(new BotInfo());
        movementMethods[4] = new RandomAreaMovement(new BotInfo());
        movementMethods[5] = new HeadOnRammingMovement(new BotInfo());
        movementMethods[6] = new LinearRammingMovement(new BotInfo());
        movementMethods[7] = new CircularRammingMovement(new BotInfo());
        movementMethods[8] = new OscillatorMovement(new BotInfo());
        movementMethods[9] = new NoMovement(new BotInfo());
        movementMethods[10] = new ButterflyMovement(new BotInfo());
        movementMethods[11] = new PerpendicularMirrorMovement(new BotInfo());
        movementMethods[12] = new PointReflectionMirrorMovement(new BotInfo());
        movementMethods[13] = new RelativeMirrorMovement(new BotInfo());
        movementMethods[14] = new HorizontalMirrorMovement(new BotInfo());
        movementMethods[15] = new VerticalMirrorMovement(new BotInfo());
        movementMethods[16] = new BasicPerpendicularMovement(new BotInfo());
        movementMethods[17] = new PerpendicularMovement(new BotInfo());
        movementMethods[18] = new AntiGravityMovement(new BotInfo());
        movementMethods[19] = new StopAndGoMovement(new BotInfo());
        movementMethods[20] = new EnemyDodgingMovement(new BotInfo());
        movementMethods[21] = new CornerMovement(new BotInfo());
        movementMethods[22] = new MinimumRiskMovement(new BotInfo());
        movementMethods[23] = new RaikoMovement(new BotInfo());
        movementMethods[24] = new DistancingMovement(new BotInfo());
        movementMethods[25] = new KeyboardMovement(new BotInfo());
    }
}