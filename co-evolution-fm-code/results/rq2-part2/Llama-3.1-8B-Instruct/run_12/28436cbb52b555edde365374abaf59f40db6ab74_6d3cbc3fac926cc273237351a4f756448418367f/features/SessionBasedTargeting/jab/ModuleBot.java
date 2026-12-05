package jab;
import jab.module.BotInfo;
import jab.module.Module;

class SessionBasedTargetingModuleBot extends Module {
    private SessionBasedTargeting sessionBasedTargeting;

    public SessionBasedTargetingModuleBot() {
        sessionBasedTargeting = new SessionBasedTargeting(this);
    }

    public void setSessionBasedTargeting(SessionBasedTargeting sessionBasedTargeting) {
        this.sessionBasedTargeting = sessionBasedTargeting;
    }

    public SessionBasedTargeting getSessionBasedTargeting() {
        return sessionBasedTargeting;
    }
}