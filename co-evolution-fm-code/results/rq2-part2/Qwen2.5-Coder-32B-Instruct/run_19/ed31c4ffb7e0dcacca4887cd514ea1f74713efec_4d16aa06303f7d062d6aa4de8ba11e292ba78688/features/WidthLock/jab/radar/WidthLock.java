package jab.radar;

import jab.module.Module;
import robocode.Rules;

public class WidthLock extends Radar {

  public WidthLock(Module bot) {
    super(bot);
  }

  public void execute() {
    if (bot.enemy != null) {
      double radarTurn = robocode.util.Utils.normalRelativeAngleRadians(bot.enemy.bearingRadians - bot.radarHeadingRadians);
      setTurnRadarRightRadians(radarTurn * Rules.RADAR_WHEEL_RATE_RADIANS / Rules.MAX_TURN_RATE_RADIANS);
    }
  }
}