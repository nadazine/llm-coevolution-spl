package jab.module;

import java.util.HashMap;
import jab.module.BotInfo;
import jab.module.SelectEnemy;

public class Module {
    private HashMap<String, Object> modules;

    public void initialize() {
        modules = new HashMap<>();
    }

    public void addModule(String moduleName) {
        // Add new radar features
        if (moduleName.equals("TheInfinityLockRadar")) {
            modules.put(moduleName, new TheInfinityLockRadar());
        } else if (moduleName.equals("WidthLock")) {
            modules.put(moduleName, new WidthLock());
        } else if (moduleName.equals("TurnMultiplierLock")) {
            modules.put(moduleName, new TurnMultiplierLock());
        } else if (moduleName.equals("LazyLock")) {
            modules.put(moduleName, new LazyLock());
        } else if (moduleName.equals("SpotlightLock")) {
            modules.put(moduleName, new SpotlightLock());
        } else if (moduleName.equals("FancyRadar")) {
            modules.put(moduleName, new FancyRadar());
        } else if (moduleName.equals("FactorLock")) {
            modules.put(moduleName, new FactorLock());
        }
    }

    public void updateModules() {
        // Update radar features when selected
        for (String moduleName : modules.keySet()) {
            if (moduleName.equals("TheInfinityLockRadar")) {
                TheInfinityLockRadar infinityLockRadar = (TheInfinityLockRadar) modules.get(moduleName);
                infinityLockRadar.update();
            } else if (moduleName.equals("WidthLock")) {
                WidthLock widthLock = (WidthLock) modules.get(moduleName);
                widthLock.update();
            } else if (moduleName.equals("TurnMultiplierLock")) {
                TurnMultiplierLock turnMultiplierLock = (TurnMultiplierLock) modules.get(moduleName);
                turnMultiplierLock.update();
            } else if (moduleName.equals("LazyLock")) {
                LazyLock lazyLock = (LazyLock) modules.get(moduleName);
                lazyLock.update();
            } else if (moduleName.equals("SpotlightLock")) {
                SpotlightLock spotlightLock = (SpotlightLock) modules.get(moduleName);
                spotlightLock.update();
            } else if (moduleName.equals("FancyRadar")) {
                FancyRadar fancyRadar = (FancyRadar) modules.get(moduleName);
                fancyRadar.update();
            } else if (moduleName.equals("FactorLock")) {
                FactorLock factorLock = (FactorLock) modules.get(moduleName);
                factorLock.update();
            }
        }
    }
}