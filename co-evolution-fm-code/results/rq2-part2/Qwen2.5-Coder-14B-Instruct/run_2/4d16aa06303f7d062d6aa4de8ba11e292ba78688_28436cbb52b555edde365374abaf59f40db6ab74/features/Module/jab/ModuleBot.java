package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new WeakestSelectEnemy(this);

    public BotInfo getLastScannedBot() {
        // Implementation to get the last scanned bot
        return null;
    }

    public BotInfo getLeaderBot() {
        // Implementation to get the leader bot
        return null;
    }
}