package jab;

domain java.lang;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        selectedSelectEnemy = new ClosestSelectEnemy(this);
    }
}