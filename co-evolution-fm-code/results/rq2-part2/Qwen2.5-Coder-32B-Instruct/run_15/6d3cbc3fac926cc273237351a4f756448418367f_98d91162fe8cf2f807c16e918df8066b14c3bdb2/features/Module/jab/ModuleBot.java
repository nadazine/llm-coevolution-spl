package jab;
import robocode.AdvancedRobot;

public abstract class ModuleBot extends AdvancedRobot implements Module {
    public ModuleBot() {
    }

    public abstract void run();

    // ... other methods and fields
}