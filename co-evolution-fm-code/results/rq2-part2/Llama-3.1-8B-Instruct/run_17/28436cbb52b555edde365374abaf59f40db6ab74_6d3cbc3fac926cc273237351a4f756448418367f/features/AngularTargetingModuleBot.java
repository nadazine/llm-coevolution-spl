package jab;

public class AngularTargetingModuleBot extends ModuleBot {

    public SelectEnemy selectedSelectEnemy = new AngularTargetingSelectEnemy(this);
    public SelectEnemy randomTargetingSelectEnemy = new NoTargetingSelectEnemy(this);
    public SelectEnemy pppAngularTargetingSelectEnemy = new PredictiveTargetingSelectEnemy(this);
}