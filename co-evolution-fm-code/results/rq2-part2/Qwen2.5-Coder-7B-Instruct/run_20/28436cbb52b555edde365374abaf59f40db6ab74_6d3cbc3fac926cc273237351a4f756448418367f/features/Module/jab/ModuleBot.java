package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot(String targetingStrategy) {
        switch (targetingStrategy) {
            case "HeadOnTargeting":
                selectedSelectEnemy = new HeadOnTargeting(this);
                break;
            case "LinearTargeting":
                selectedSelectEnemy = new LinearTargeting(this);
                break;
            case "CircularTargeting":
                selectedSelectEnemy = new CircularTargeting(this);
                break;
            // Handle new targeting strategies similarly
            default:
                selectedSelectEnemy = new HeadOnTargeting(this);
        }
    }

    public void selectEnemy() {
        selectedSelectEnemy.select();
    }
}