package jab;

public class RandomTargetingModuleBot extends ModuleBot {

    public SelectEnemy selectedSelectEnemy = new RandomTargetingSelectEnemy(this);
    public SelectEnemy ppadddrTargetingSelectEnemy = new PredictiveTargetingSelectEnemy(this);
    public SelectEnemy randomTargetingSelectEnemy = new NoTargetingSelectEnemy(this);
}