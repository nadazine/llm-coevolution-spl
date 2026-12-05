package jab.targeting;

import jab.module.Bot;
import jab.module.Gun;
import jab.radar.Radar;
import jab.targeting.Targeting;

public class AreaTargeting extends Targeting {
    private Bot bot;
    private String areaName;
    private float areaSize;

    public AreaTargeting(Bot bot, String areaName, float areaSize) {
        this.bot = bot;
        this.areaName = areaAreaName;
        this.areaSize = areaSize;
    }

    @Override
    public void collectBullets() {
        // Logic for targeting in an area pattern
    }

    @Override
    public void fire() {
        // Firing logic for targeting in an area pattern
    }
}