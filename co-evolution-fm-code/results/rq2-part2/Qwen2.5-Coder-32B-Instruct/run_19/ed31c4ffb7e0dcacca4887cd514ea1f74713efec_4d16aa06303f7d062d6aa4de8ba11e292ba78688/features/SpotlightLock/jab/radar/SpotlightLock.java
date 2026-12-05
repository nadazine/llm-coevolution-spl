package jab.radar;

import jab.module.Module;
import robocode.util.Utils;

public class SpotlightLock extends Radar {

  public SpotlightLock(Module bot) {
    super(bot);
  }

  public void execute() {
    if (bot.enemy != null) {
      double radarTurn = Utils.normalRelativeAngleRadians(bot.enemy.bearingRadians - bot.radarHeadingRadians);
      setTurnRadarRightRadians(radarTurn);
      setTurnGunRightRadians(bot.radarTurn);
    }
  }
}