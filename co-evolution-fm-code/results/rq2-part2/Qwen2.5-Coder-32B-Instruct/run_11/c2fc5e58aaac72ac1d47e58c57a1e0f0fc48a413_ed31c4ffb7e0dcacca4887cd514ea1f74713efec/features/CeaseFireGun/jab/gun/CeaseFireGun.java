package jab.gun;

import robocode.AdvancedRobot;
import robocode.HitRobotEvent;
import robocode.ScannedRobotEvent;
import jab.module.BotInfo;
import jab.module.Gun;
import jab.module.Module;

public class CeaseFireGun extends Gun {

    public CeaseFireGun(Module bot) {
        super(bot);
    }

    public void onScannedRobot(ScannedRobotEvent ev) {
        bot.updateBotInfo(ev);
    }

    public void onHitRobot(HitRobotEvent ev) {
        bot.updateBotInfo(ev);
    }

    public void onTick() {
        // Cease fire, do nothing
    }
}