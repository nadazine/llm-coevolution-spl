package jab;

import jab.module.Part;
import jab.module.Radar;
import jab.module.Targeting;
import jab.module.Movement;
import jab.module.SelectEnemy;
import jab.module.Gun;

import jab.module.BulletInfo;
import jab.module.BulletInfoEnemy;
import jab.module.BotInfo;
import jab.radar.SpinningRadar;
import jab.radar.MouseRadar;
import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.MouseTargeting;
import jab.movement.NoMovement;
import jab.movement.KeyboardMovement;
import jab.selectEnemy.WeakestSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.ClosestSelectEnemy;
import jab.gun.MaximumPowerGun;
import jab.gun.CeaseFireGun;
import jab.gun.MouseClickGun;

public class ModuleBot extends Module implements IBot {
    
    Radar selectRadar = new SpinningRadar(this);
    Targeting selectTargeting = new HeadOnTargeting(this);
    Movement selectMovement = new NoMovement(this);
    SelectEnemy selectedSelectEnemy = new WeakestSelectEnemy(this);
    Gun selectGun = new MaximumPowerGun(this);
    
    // Additional methods and logic as before...
    
    @Override
    public void run() {
        while(true) {
            selectRadar.scan();
            selectRadar.updateBotsInfo();
            selectedSelectEnemy.select();
            selectTargeting.targetEnemy(bot.enemy);
            selectGun.fire();
            selectMovement.move();
            execute();
        }
    }
}