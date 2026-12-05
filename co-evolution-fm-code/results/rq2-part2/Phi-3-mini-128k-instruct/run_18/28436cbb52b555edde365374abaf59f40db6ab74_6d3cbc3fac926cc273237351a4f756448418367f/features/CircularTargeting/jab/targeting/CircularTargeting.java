package features.CircularTargeting.jab.targeting;

public class CircularTargeting extends SimpleTargeting {
    public CircularTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        // Implement circular targeting algorithm
    }
}

public class SimpleTargeting {
    protected Module bot;

    public SimpleTargeting(Module bot) {
        this.bot = bot;
    }
}