package gun;
importjab.module.BotInfo;
importjab.module.Gun;

public class DistancePowerGun extends Gun {
    private double maxPower;
    private double minPower;

    public DistancePowerGun(Module bot) {
        super(bot);
        maxPower = 100;
        minPower = 0;
    }

    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double distance = enemy.distance;
            double power = minPower + (maxPower - minPower) * (1 - distance / 1000);
            setPower(power);
            System.out.println("Firing with power based on distance: " + power);
        }
    }
}