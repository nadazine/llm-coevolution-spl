package jab.module;

import robocodeepsimulator.RobocodeSimulator;

public class Module {

    public SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this);
    
    public CeaseFireGun selectedGun = new CeaseFireGun(this);

    public BotInfo selectNextEnemy() {
	        return selectedSelectEnemy.select(this);
        	}
            
    public BulletInfo nextFire() {
        this.gun = selectedGun;
        return gun.getBullet();
        }
            						nextFire() {
        this.gun = selectedGun;
        return gun.getBullet();
        }

    protected Bullet gson
            						public BulletInfo nextFire() {
        this.gun = selectedGun;
        return gun.getBullet();
        }
            					public void fire() {
		        if(!selectedGun_SHOULD_FIRE){ selectedGun.fire();
		        
		        }
		                selectedGun.updateNextBullet();
	    }

    }