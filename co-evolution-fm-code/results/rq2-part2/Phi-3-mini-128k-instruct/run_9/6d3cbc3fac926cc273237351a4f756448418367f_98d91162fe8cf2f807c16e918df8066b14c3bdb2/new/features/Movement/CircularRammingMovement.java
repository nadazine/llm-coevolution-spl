package features.Movement;
import features.Moveable;

public class CircularRammingMovement implements Movement {
    private Moveable module;

    public CircularRammingMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for circular ramming with tight radius bounds
        // Logic to keep the ramming path tightly circling around the target
    }
}