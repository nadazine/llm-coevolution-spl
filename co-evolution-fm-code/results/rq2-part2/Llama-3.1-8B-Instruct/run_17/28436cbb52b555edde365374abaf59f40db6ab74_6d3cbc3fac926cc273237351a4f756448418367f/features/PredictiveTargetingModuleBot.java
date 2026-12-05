package jab;

public class PredictiveTargetingModuleBot extends ModuleBot {

    public SelectEnemy selectedSelectEnemy = new PredictiveTargetingSelectEnemy(this);
    public SelectEnemy randomTargetingSelectEnemy = new NoTargetingSelectEnemy(this);
    public SelectEnemy pppRedictiveTargetingSelectEnemy = new RandomTargetingSelectEnemy(this);
}