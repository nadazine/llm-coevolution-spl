package jab.movement;

public class NoMovement extends Movement {

    public NoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // No movement logic
    }

}