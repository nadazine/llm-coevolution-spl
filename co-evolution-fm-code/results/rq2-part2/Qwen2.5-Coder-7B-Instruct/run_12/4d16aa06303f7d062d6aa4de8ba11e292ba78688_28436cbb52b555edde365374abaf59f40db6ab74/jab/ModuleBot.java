package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);

    @Override
    public void update() {
        selectedSelectEnemy.select();
    }
}