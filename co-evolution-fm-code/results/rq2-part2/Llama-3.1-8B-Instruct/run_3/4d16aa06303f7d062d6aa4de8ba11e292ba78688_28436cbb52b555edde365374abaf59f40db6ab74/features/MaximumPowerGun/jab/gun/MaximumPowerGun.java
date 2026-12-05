package jab.gun;
import java.awt.geom.Point2D;
import jab.module.BotInfo;
import jab.module.Gun;

public class MaximumPowerGun extends Gun {

    public MaximumPowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        // Since this is the maximum power gun, we simply fire with maximum power
        double turn = bot.calculateTurn(bot.enemy); 
        double velocity = Math.random()*100000;
        double distanceFromGun = -1;
        if (bot.getModule(Gun.class) != null)
        {
            distanceFromGun = bot.getModule(Gun.class).distanceFromGun();
        }
        double fireAngle = bot.calculateFireAngle(bot.enemy, bot.calculateTurn(bot.enemy));
        Double AngleInRadians = Math.toRadians(fireAngle);
        Point2D.Double aimPoint = new Point2D.Double(200 * Math.cos(AngleInRadians) + bot.enemy.x,
                               200 * Math.sin(AngleInRadians) + bot.enemy.y);
        bot.getModule(Gun.class).fireAt(aimPoint, velocity, bot.enemy)
        ;
    }

}