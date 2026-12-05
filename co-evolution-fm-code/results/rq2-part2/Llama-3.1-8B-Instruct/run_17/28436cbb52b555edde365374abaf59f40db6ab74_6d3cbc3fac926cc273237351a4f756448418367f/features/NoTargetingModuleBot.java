package jab;

public class NoTargetingModuleBot extends ModuleBot {

    public SelectEnemy selectedSelectEnemy = new NoTargetingSelectEnemy(this);
    public SelectEnemy pppRedictiveTargetingSelectEnemy = new PredictiveTargetingSelectEnemy(this);
    public SelectEnemy randomTargetingSelectEnemy = new RandomTargetingSelectEnemy(this);
}