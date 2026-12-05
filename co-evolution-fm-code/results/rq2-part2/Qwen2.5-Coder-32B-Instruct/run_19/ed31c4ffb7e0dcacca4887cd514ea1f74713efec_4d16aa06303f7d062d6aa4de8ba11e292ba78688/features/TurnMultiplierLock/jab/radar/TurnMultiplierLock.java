package jab.radar;

import jab.module.Module;
import robocode.util.Utils;

public class TurnMultiplierLock extends Radar {

  private final double turnMultiplier;

  public TurnMultiplierLock(Module bot, double turnMultiplier) {
    super(bot);
    this.turnMultiplier = turnMultiplier;
  }

  public void execute() {
    if (bot.enemy != null) {
      double radarTurn = Utils.normalRelativeAngleRadians(bot.enemy.bearingRadians - bot.radarHeadingRadians);
      setTurnRadarRightRadians(radarTurn * turnMultiplier);
    }
  }
}