package jab;

public class ModuleBot extends Module {
    Targeting targeting;
    // Other features...

    public ModuleBot() {
        // Initialize targeting based on selected feature
        targeting = new PatternMatching(this);
        // Additional initializations
    }

    public void update() {
        // Update logic
        targeting.target();
        // Update other features
    }
}