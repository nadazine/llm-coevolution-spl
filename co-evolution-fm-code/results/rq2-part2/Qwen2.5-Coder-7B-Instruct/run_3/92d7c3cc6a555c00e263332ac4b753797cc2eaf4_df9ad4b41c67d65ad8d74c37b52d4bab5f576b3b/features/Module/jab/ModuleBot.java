package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this); // AssumingStrongestSelectEnemy already exists
    Targeting targeting;

    public ModuleBot() {
        targeting = new GuessFactorTargeting(this);
    }

    public void control() {
        selectedSelectEnemy.select();
        targeting.target();
    }
}