package jab.radar;
import robocode.util.Constants;

public class SpotlightLock {

    private Radar radar;

    public SpotlightLock(Radar radar) {
        this.radar = radar;

    }

    public void lock() {
        double angle = Math.atan2(radar.getEnemy().getY()-radar.getBotsInfo().get().getY(), radar.getEnemy().getX()-radar.getBotsInfo().get().getX());
        radar.getModule().getLights().lock(angle);
    }
}