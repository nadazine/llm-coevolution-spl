package features.Module.jab.module;

public abstract class Targeting {
    public ModuleBot bot;

    public Targeting(ModuleBot bot) {
        this.bot = bot;
    }

    public abstract void target(double angle);
}