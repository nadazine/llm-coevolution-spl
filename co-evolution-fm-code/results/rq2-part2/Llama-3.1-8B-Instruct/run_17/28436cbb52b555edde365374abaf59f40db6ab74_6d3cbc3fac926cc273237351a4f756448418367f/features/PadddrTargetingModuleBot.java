package jab;

public class PadddrTargetingModuleBot extends ModuleBot {

    public SelectEnemy selectedSelectEnemy = new PredictiveTargetingSelectEnemy(this);
    public SelectEnemy ppadddrTargetingSelectEnemy = new RandomTargetingSelectEnemy(this);
    public SelectEnemy randomTargetingSelectEnemy = new NoTargetingSelectEnemy(this);
}