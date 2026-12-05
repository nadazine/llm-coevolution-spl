package jab;

public class PatternMatchingModuleBot extends ModuleBot {

    public SelectEnemy selectedSelectEnemy = new PatternMatchingSelectEnemy(this);
    public SelectEnemy randomTargetingSelectEnemy = new NoTargetingSelectEnemy(this);
}