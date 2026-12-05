package features.Movement;
import features.Button;
import features.Moveable;

public class CornerMovement implements Movement {
    private Moveable module;

    public CornerMovement(Moveable module, Button cornerButton) {
        this.module = module;
        this.cornerButton = cornerButton;
    }
    
    @Override
    public void move() {
        // Implementation for movement that focuses on corner positions
        // Driven by a button press or tactic
    }
}