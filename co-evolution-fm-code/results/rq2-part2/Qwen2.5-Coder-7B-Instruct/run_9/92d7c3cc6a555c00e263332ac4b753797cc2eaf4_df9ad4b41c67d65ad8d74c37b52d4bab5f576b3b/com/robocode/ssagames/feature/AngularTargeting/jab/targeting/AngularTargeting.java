package com.robocode.ssagames.feature.AngularTargeting.jab.targeting;
import java.util.Iterator;
import com.robocode.ssagames.feature.AngularTargeting.jab.module.BotInfo;
import com.robocode.ssagames.feature.AngularTargeting.jab.module.Module;
public class AngularTargeting extends Module {
    public void target() {
        Iterator<BotInfo> iterator = botsInfo.values().iterator();
        double minAngle = Double.MAX_VALUE;
        BotInfo target = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && Math.abs(e.angle) < minAngle) {
                target = e;
                minAngle = Math.abs(e.angle);
            }
        }
        this.target = target;
    }
}