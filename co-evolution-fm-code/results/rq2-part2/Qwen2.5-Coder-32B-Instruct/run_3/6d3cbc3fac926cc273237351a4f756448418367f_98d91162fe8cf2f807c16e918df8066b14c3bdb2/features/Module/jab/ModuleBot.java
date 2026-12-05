package jab;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ModuleBot extends Module {
    Movement movement = new NoMovement(this);
    Targeting targeting = new NoTargeting(this);
    Radar radar = new NoRadar(this);
    Gun gun = new NoGun(this);
    SelectEnemy selectEnemy = new NoSelectEnemy(this);
    Special special = new NoSpecial(this);
    Movement[] movements = {
        new BasicWallsMovement(this),
        new WallsMovementWithWallSmoothing(this),
        new BasicRandomMovement(this),
        new TimeBasedRandomMovement(this),
        new RandomAreaMovement(this),
        new HeadOnRammingMovement(this),
        new LinearRammingMovement(this),
        new CircularRammingMovement(this),
        new OscillatorMovement(this),
        new NoMovement(this),
        new ButterflyMovement(this),
        new PerpendicularMirrorMovement(this),
        new PointReflectionMirrorMovement(this),
        new RelativeMirrorMovement(this),
        new HorizontalMirrorMovement(this),
        new VerticalMirrorMovement(this),
        new BasicPerpendicularMovement(this),
        new PerpendicularMovement(this),
        new AntiGravityMovement(this),
        new StopAndGoMovement(this),
        new EnemyDodgingMovement(this),
        new CornerMovement(this),
        new MinimumRiskMovement(this),
        new RaikoMovement(this),
        new DistancingMovement(this),
        new KeyboardMovement(this)
    };
    Map<String, Movement> movementMap = new HashMap<>();

    public ModuleBot() {
        super();
        // default setup, can be changed by configure method
        selectEnemy(selectedSelectEnemy);
        selectRadar(selectedRadar);
        selectTargeting(selectedTargeting);
        selectGun(selectedGun);
        selectSpecial(selectedSpecial);
        selectMovement(selectedMovement);

        for(Movement m : movements) {
            movementMap.put(m.getClass().getSimpleName(), m);
        }
    }

    public void configure(String selectedMovement, String radarSelection, String targetingSelection, String gunSelection, String selectEnemySelection, String specialSelection) {
        selectMovement((Movement) movementMap.get(selectedMovement));
        selectRadar(mapModules.get(radarSelection));
        selectTargeting(mapModules.get(targetingSelection));
        selectGun(mapModules.get(gunSelection));
        selectEnemy(mapModules.get(selectEnemySelection));
        selectSpecial(mapModules.get(specialSelection));
    }

    public void selectMovement(Movement selectedMovement) {
        movement = selectedMovement;
    }
}