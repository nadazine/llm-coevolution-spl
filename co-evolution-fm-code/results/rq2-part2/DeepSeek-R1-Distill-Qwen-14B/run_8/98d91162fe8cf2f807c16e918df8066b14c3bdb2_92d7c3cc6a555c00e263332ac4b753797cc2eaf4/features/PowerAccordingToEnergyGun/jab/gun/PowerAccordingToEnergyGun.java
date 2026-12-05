package jab.gun;

import java.util.Map;

import jab.module.BotInfo;
import jab.module.Module;

public class PowerAccordingToEnergyGun extends Module {

    private BotInfo enemy;
    private double energy;
    private Map<String, Double> energyToPowerMap;

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
        energy = 100.0;
        energyToPowerMap = new java.util.HashMap<>();
        energyToPowerMap.put("50", 0.5);
        energyToPowerMap.put("75", 1.0);
        energyToPowerMap.put("100", 1.5);
    }

    public void setEnergy(double energy) {
        this.energy = energy;
    }

    public double calculatePower() {
        String key = String.valueOf((int) Math.min(energy, 100));
        if (energyToPowerMap.containsKey(key)) {
            return energyToPowerMap.get(key);
        }
        return 1.0;
    }
}