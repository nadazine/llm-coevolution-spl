package jab.gun;
import jab.module.Module;
import robocodeepsimulator.RobocodeSimulator;

public class CeaseFireGun {

    private Module bot;

    public CeaseFireGun(Module bot) {
        this.bot = bot;
        this.bot.setFire(true);
    
    }

    public void updateNextBullet() {
	        bot.setFire(false);
        }

    public void shoot() {
	        // do nothing
            }

}