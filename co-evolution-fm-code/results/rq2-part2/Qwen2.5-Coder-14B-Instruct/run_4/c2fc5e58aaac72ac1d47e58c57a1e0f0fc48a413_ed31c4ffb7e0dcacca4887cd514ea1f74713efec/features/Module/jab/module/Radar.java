package features.Module.jab.module;

public abstract class Radar {
    public ModuleBot bot;

    public Radar(ModuleBot bot) {
        this.bot = bot;
    }

    public abstract void sweep();
}