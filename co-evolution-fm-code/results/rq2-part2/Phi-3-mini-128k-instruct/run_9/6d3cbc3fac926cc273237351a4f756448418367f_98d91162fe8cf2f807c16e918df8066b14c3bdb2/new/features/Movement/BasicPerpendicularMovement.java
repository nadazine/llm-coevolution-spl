package features.Movement;
import features.Button;
import features.Moveable;

public class BasicPerpendicularMovement implements Movement {
    private Moveable module;
    private Button perpendicularButton;

    public BasicPerpendicularMovement(Moveable module, Button perpendicularButton) {
        this.module = module;
        this.perpendicularButton = perpendicularButton;
    }
    
    @Override
    public void move() {
        // Implementation for a basic perpendicular movement
        // Uses the given button to change direction at a 90-degree angle
    }
}