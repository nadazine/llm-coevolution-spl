package features.Module.jab.module;

public abstract class Module {
    public ModuleBot bot;

    public Module(ModuleBot bot) {
        this.bot = bot;
    }
}