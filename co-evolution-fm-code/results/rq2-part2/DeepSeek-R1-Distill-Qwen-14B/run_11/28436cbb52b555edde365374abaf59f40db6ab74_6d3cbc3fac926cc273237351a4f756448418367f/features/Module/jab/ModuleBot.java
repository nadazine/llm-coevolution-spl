package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Targeting targeting;

    public ModuleBot() {
        // Initialize targeting features
        targeting = new CircularTargeting(this);
    }
}