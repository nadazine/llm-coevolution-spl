package jab.targeting;

import jab.module.BulletInfo;
import jab.module.Targeting;

public class MouseTargeting implements Targeting {
    public MouseTargeting(Module bot) {}

    public double target(double distance) {
        return distance;
    }
}