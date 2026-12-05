package jab.gun;

import jab.module.Gun;
import robocode.AdvancedRobot;

public class ChaseBullet extends Gun {

    public ChaseBullet(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void run() {
        while (true) {
            execute();
        }
    }

    @Override
    public void onScannedRobot() {
        // Simple bullet chasing logic
        bot.turnGunRight(bot.getHeading() - bot.getGunHeading() + bot.getBearing());
        bot.fire(3);
    }
}