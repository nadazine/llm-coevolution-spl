package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        if (hasFeature("LeaderSelectEnemy")) {
            selectedSelectEnemy = new LeaderSelectEnemy(this);
        }
        // Remove the following line and any others referencing removed features
        // selectedSelectEnemy = new ClosestSelectEnemy(this);
    }
}