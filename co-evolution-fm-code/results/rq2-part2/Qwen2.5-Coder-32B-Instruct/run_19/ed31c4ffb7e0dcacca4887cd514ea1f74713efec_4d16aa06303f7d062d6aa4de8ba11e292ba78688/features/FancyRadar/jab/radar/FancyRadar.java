package jab.radar;

import jab.module.Module;
import robocode.Rules;
import robocode.util.Utils;

public class FancyRadar extends Radar {

  public FancyRadar(Module bot) {
    super(bot);
  }

  public void execute() {
    if (bot.enemy != null) {
      double radarTurn = Utils.normalRelativeAngleRadians(bot.enemy.bearingRadians - bot.radarHeadingRadians) * Rules.RADAR_WHEEL_RATE_RADIANS / Rules.MAX_TURN_RATE_RADIANS * 1.2;
      setTurnRadarRightRadians(radarTurn);
    }
  }
}