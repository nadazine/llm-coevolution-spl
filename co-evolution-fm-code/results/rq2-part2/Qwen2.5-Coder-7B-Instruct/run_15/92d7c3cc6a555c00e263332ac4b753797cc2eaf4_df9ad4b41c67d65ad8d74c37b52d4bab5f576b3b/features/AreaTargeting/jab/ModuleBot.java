package jab;

public class ModuleBot {
    Module module = new Module(this);
}

class Module {
    AreaTargeting areaTargeting = new AreaTargeting(this);
    Module(ModuleBot bot) {
        // Initialize other features based on feature model
    }
}

class AreaTargeting {
    ModuleBot bot;
    AreaTargeting(ModuleBot bot) {
        this.bot = bot;
    }

    public void target() {
        // Area targeting logic
    }
}