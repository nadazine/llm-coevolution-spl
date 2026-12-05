package jab;

import jab.module.Module;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {
    StrongestSelectEnemy strongestSelectEnemy = new StrongestSelectEnemy(this);
    WeakestSelectEnemy weakestSelectEnemy = new WeakestSelectEnemy(this);
    GuessFactorTargeting guessFactorTargeting = new GuessFactorTargeting(this);

    @Override
    public void doStep() {
        strongestSelectEnemy.select();
        weakestSelectEnemy.select();
        guessFactorTargeting.target();
    }
}