package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    public ModuleBot() {
        selectedSelectEnemy = new WeakestSelectEnemy(this);
    }
}