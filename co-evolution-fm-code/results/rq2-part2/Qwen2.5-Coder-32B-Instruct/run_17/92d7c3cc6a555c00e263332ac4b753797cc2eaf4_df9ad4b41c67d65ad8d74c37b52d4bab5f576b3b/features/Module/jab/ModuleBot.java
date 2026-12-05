package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        // Initializations for the bot
        radar = new FancyRadar(this);
        gun = new MaximumPowerGun(this);
        movement = new LinearRammingMovement(this);
        targeting = new GuessFactorTargeting(); // Added GuessFactorTargeting
        selectEnemy = new LeaderSelectEnemy(this);
        special = new Special(this);
    }
}