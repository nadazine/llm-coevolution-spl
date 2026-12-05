package jab;

public class PatternMatchingGunModuleBot extends ModuleBot {

    public SelectEnemy selectedSelectEnemy = new PatternMatchingSelectEnemy(this);
    public SelectEnemy randomTargetingSelectEnemy = new NoTargetingSelectEnemy(this);
}