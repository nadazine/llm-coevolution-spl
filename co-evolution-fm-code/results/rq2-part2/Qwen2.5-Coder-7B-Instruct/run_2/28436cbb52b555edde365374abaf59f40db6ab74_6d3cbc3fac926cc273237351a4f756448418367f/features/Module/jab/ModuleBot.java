package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Targeting targeting;

    public ModuleBot() {
        // Initialize targeting
        this.targeting = new HeadOnTargeting(this);
    }

    // Other methods and logic
}