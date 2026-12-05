package jab;

import jab.module.BotInfo;
import jab.module.Gun;

public class Controller {
    private BotInfo botInfo;
    private Gun gun;

    public Controller(BotInfo botInfo, Gun gun) {
        this.botInfo = botInfo;
        this.gun = gun;
    }

    public void update(double deltaTime) {
        // Update logic here
    }

    public void control() {
        // Control logic here
        double power = calculatePower();
        gun.fire(power);
    }

    private double calculatePower() {
        // Power calculation logic here
        return 1.0;
    }
}