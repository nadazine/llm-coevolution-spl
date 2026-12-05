package jab.radar;

import jab.module.Module;
import robocode.Rules;

public class LazyLock extends Radar {

  public LazyLock(Module bot) {
    super(bot);
  }

  public void execute() {
    if (bot.enemy != null) {
      double radarTurn = (bot.enemy.bearingRadians - bot.radarHeadingRadians) * Rules.RADAR_WHEEL_RATE_RADIANS / Rules.MAX_TURN_RATE_RADIANS * 0.9;
      setTurnRadarRightRadians(radarTurn);
    }
  }
}