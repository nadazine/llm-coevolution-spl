package gun;
importjab.module.BotInfo;
importjab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {
    private double minPower;
    private double maxPower;

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
        minPower = 0;
        maxPower = 100;
    }

    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = minPower + (maxPower - minPower) * (enemy.energy / 100);
            setPower(power);
            System.out.println("Firing with power based on enemy energy: " + power);
        }
    }
}