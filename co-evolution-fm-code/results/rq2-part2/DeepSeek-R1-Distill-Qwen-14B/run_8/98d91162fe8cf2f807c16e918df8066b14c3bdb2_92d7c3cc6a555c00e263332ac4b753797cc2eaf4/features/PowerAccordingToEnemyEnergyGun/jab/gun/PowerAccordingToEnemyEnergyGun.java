package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;

public class PowerAccordingToEnemyEnergyGun extends Module {

    private BotInfo enemy;
    private double enemyEnergy;
    private double power;
    private Map<String, Double> energyToPowerMap;

    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
        enemyEnergy = 100.0;
        energyToPowerMap = new java.util.HashMap<>();
        energyToPowerMap.put("50", 0.5);
        energyToPowerMap.put("75", 1.0);
        energyToPowerMap.put("100", 1.5);
    }

    public void setEnemyEnergy(double energy) {
        this.enemyEnergy = energy;
    }

    public double calculatePower() {
        String key = String.valueOf((int) Math.min(enemyEnergy, 100));
        if (energyToPowerMap.containsKey(key)) {
            return energyToPowerMap.get(key);
        }
        return 1.0;
    }
}