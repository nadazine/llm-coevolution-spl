package jab;
import jab.module.BotInfo;
import jab.module.Module;

class PredictiveTargetingModuleBot extends Module {
    private PredictiveTargeting predictiveTargeting;

    public PredictiveTargetingModuleBot() {
        predictiveTargeting = new PredictiveTargeting(this);
    }

    public void setPredictiveTargeting(PredictiveTargeting predictiveTargeting) {
        this.predictiveTargeting = predictiveTargeting;
    }

    public PredictiveTargeting getPredictiveTargeting() {
        return predictiveTargeting;
    }
}