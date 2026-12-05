package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

class MouseTargeting{
    public MouseTargeting(Module bot) {} 
    public void target() {} 
}

class MouseTargetingModuleBot extends ModuleBot {
    protected MouseTargeting targeting;

    public MouseTargetingModuleBot(MessageRecognizer messageRecognizer) {
        super(messageRecognizer);
        this.targeting = new MouseTargeting(this);
    }

    @Override
    public void select() {
        super.select();
        targeting.target();
    }
}