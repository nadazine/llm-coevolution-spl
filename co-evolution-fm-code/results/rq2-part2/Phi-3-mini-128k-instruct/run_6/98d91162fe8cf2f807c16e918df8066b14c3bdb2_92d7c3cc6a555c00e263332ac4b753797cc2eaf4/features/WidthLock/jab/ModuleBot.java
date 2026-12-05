package jab;

import jab.module.BotConfig;

import jab.module.Module;

import jab.select.SelectTarget;

public class WidthLockModuleBot extends ModuleBot {

    private WidthLock widthLock;

    public WidthLockModuleBot(Module module, BotConfig config) {
        super(module, config);
        widthLock = new WidthLock(config);
    }

    @Override
    public void onSelect(SelectTarget target) {
        if (!widthLock.isLocked() && widthLock.isConsideredTarget(target.getX(), target.getY())) {
            select(target);
        }
    }
}