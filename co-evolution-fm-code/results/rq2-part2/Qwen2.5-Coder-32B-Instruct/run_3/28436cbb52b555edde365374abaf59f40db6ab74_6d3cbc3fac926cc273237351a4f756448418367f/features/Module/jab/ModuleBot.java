package jab;
import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.Gun;
import jab.targeting.CircularTargeting;
import jab.targeting.PredictiveTargeting;
import jab.targeting.RandomTargeting;
import jab.targeting.NoTargeting;
import jab.targeting.AngularTargeting;
import jab.targeting.SymbolicPatternMatcher;
import jab.targeting.PatternMatching;
import jab.targeting.PatternMatchingGun;
import jab.targeting.BulletShielding;
import jab.targeting.AreaTargeting;
public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Targeting selectedTargeting;
    Movement selectedMovement;
    Radar selectedRadar;
    Gun selectedGun;
    public ModuleBot() {
        super();
        selectedSelectEnemy = new StrongestSelectEnemy(this);
        selectedMovement = new NoMovement(this);
        selectedRadar = new MouseRadar(this);
        selectedGun = new MaximumPowerGun(this);
    }
    public ModuleBot(SelectEnemy selEnemy, Targeting targeting, Movement movement, Radar radar, Gun gun) {
        super();
        this.selectedSelectEnemy = selEnemy;
        this.selectedTargeting = targeting;
        this.selectedMovement = movement;
        this.selectedRadar = radar;
        this.selectedGun = gun;
    }
    public void setTargeting(Targeting targeting) {
        this.selectedTargeting = targeting;
    }
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        selectedRadar.scan(e);
        selectedSelectEnemy.select();
        selectedTargeting.target(e);
    }
    public void onRobotDeath(robocode.RobotDeathEvent event) {
        selectedSelectEnemy.onRobotDeath(event);
    }
    public void onHitByBullet(robocode.HitByBulletEvent event) {
        if (selectedTargeting instanceof BulletShielding) {
            ((BulletShielding) selectedTargeting).onHitByBullet(event);
        }
    }
    public void onHitRobot(robocode.HitRobotEvent event) {
        if (selectedTargeting instanceof AreaTargeting) {
            ((AreaTargeting) selectedTargeting).onHitRobot(event);
        }
    }
}