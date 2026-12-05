package jab;

public class ModuleBot extends Module {
    SelectEnemy selectEnemy = new FeatureHandler().getSelectEnemy();
}

public class FeatureHandler {
    public SelectEnemy getSelectEnemy() {
        return new LeaderSelectEnemy(this);
    }
}