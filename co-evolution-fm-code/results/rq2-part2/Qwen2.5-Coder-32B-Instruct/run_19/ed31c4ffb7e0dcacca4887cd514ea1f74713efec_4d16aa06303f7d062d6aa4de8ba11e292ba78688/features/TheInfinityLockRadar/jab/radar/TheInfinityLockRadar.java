package jab.radar;

import jab.module.Module;
import robocode.RadarRules;

public class TheInfinityLockRadar extends Radar {

  public TheInfinityLockRadar(Module bot) {
    super(bot);
  }

  public void execute() {
    if (bot.enemy != null) {
      setTurnRadarRightRadians(Double.POSITIVE_INFINITY);
    }
  }
}