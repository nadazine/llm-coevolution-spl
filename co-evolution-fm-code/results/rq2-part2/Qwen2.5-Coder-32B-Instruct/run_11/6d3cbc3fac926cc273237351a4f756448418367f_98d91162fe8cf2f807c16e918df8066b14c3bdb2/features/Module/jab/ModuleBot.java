package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        super();
        // Initialize the selected movement based on the feature model
    }

    // Depending on the feature model, enable the corresponding movement feature
    // For example, if 'BasicRandomMovement' is enabled:
    
    // Movement selectedMovement = new BasicRandomMovement(this);
    
    // Override the move() method to use the selected movement
    @Override
    public void move() {
        selectedMovement.move();
    }
}