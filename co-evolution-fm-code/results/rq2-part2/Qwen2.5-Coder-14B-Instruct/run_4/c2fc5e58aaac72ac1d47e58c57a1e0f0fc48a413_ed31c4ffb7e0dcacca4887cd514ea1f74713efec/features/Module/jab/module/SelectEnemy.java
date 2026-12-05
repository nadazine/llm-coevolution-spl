package features.Module.jab.module;

public abstract class SelectEnemy {
    public ModuleBot bot;

    public SelectEnemy(ModuleBot bot) {
        this.bot = bot;
    }

    public abstract void select();
}