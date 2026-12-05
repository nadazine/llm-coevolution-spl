package jab.targeting;

public class NoTargeting extends Targeting {
    public NoTargeting(Module bot) {
        super(bot);
    }

    public void aim() {
        // Do nothing
    }
}