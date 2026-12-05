package jab;

public abstract class Module {
    public ModuleBot bot;
    protected Map<String, BotInfo> botsInfo;
    public ModuleBot enemyTarget;

    public abstract Module selectEnemy();

    public abstract void execute();

    public abstract Movement moveMouse();

    public abstract void turnMovement();

    public abstract void jumpedGun();

    public abstract void emulateKeyboard Radar(Radar radar);

    public abstract void emulateKeyboard Movement(Movement movement);

    public boolean hasFeature(String featureName) {
        // Implement logic to check if the ModuleBot has the specified feature
        // This is a placeholder method and should be implemented based on the actual feature model
        return false;
    }
}