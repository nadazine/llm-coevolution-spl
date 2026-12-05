package jab.targeting;

public class NoTargeting extends Targeting {
    public NoTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void target() {
        // No targeting implementation
        // Bot does not target any enemy
        // Implementation details omitted for brevity
    }
}