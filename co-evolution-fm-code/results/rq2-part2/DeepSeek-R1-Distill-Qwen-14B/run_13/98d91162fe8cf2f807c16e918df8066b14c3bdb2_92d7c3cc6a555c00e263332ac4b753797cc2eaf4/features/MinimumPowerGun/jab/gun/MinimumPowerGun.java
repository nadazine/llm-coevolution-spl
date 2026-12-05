package gun;
importjab.module.BotInfo;
importjab.module.Gun;

public class MinimumPowerGun extends Gun {
    private double minPower;

    public MinimumPowerGun(Module bot) {
        super(bot);
        minPower = 10;
    }

    public void fire() {
        setPower(minPower);
        System.out.println("Firing at minimum power: " + minPower);
    }
}