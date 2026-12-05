package jab.radar;

import jab.module.Module;
import robocode.util.Utils;

public class FactorLock extends Radar {

  private final double factor;

  public FactorLock(Module bot, double factor) {
    super(bot);
    this.factor = factor;
  }

  public void execute() {
    if (bot.enemy != null) {
      double radarTurn = Utils.normalRelativeAngleRadians(bot.enemy.bearingRadians - bot.radarHeadingRadians) * factor;
      setTurnRadarRightRadians(radarTurn);
    }
  }
}