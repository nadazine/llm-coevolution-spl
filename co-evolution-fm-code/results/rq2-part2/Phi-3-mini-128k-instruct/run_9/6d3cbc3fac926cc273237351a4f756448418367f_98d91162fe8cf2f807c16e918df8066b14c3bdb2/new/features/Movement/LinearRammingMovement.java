package features.Movement;
import features.Moveable;

public class LinearRammingMovement implements Movement {
    private Moveable module;
    
    public LinearRammingMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for a linear approach to ramming
        // Adjust the bot's path to be linear and hostile
    }
}