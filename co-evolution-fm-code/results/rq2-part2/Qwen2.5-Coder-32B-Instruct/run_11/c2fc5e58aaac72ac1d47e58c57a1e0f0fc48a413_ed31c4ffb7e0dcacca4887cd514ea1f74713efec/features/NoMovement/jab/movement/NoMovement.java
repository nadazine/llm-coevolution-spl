package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.BotInfo;
import jab.module.Movement;
import jab.module.Module;

public class NoMovement extends Movement {

    public NoMovement(Module bot) {
        super(bot);
    }

    public void onScannedRobot(ScannedRobotEvent ev) {
        bot.updateBotInfo(ev);
    }

    public void onTick() {
        // No movement, do nothing
    }
}