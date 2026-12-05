package jab;
import jab.module.Module;
import jab.module.Movement;
import jab.module.SelectEnemy;
import jab.module.Gun;
import jab.module.Radar;
import jab.module.Targeting;
import jab.movement.QuietMovement;
import jab.targeting.HeadOnTargeting;
import jab.radar.SpinningRadar;
import jab.gun.MaximumPowerGun;
import jab.selectEnemy.ClosestSelectEnemy;

public class ModuleBot extends AdvancedRobot implements Module {
    private Movement movement;
    private Targeting targeting;
    private Radar radar;
    private Gun gun;
    private SelectEnemy selectEnemy;
    
    @Override
    public void run() {
        movement = new QuietMovement(this);
        targeting = new HeadOnTargeting(this);
        radar = new SpinningRadar(this);
        gun = new MaximumPowerGun(this);
        selectEnemy = new ClosestSelectEnemy(this);
        
        while (true) {
            movement.move();
            radar.scan();
            selectEnemy.select();
            targeting.calculate();
            gun.fire();
            execute();
        }
    }
}