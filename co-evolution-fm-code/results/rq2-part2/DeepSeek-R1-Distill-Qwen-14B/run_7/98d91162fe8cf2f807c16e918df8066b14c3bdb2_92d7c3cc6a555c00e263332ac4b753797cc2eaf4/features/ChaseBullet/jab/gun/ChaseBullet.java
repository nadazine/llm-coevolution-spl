package jab.gun;

import jab.module.Gun;
import java.util.Timer;
import java.util.TimerTask;

public class ChaseBullet extends Gun {
    private Timer chaseTimer;
    private double startTime;

    public ChaseBullet(Module bot) {
        super(bot);
        chaseTimer = new Timer();
        startTime = 0.0;
    }

    protected void fire() {
        if (bot.radar.getTarget() != null) {
            double currentTime = bot.clock.getTimeInSeconds();
            double delta = currentTime - startTime;
            gunPower = 1.0 - (delta * 0.25);
            if (gunPower < 0) gunPower = 0;
            gunPower = Math.min(1.0, gunPower);
        }
    }

    public void startChase() {
        startTime = bot.clock.getTimeInSeconds();
        chaseTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (bot.radar.getTarget() != null) {
                    fire();
                }
            }
        }, 0, 100);
    }
}