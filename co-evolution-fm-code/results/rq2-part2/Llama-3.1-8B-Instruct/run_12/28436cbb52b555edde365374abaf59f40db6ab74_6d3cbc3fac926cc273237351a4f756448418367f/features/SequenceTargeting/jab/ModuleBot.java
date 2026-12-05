package jab;
import jab.module.BotInfo;
import jab.module.Module;

class SequenceTargetingModuleBot extends Module {
    private SequenceTargeting sequenceTargeting;

    public SequenceTargetingModuleBot() {
        sequenceTargeting = new SequenceTargeting(this);
    }

    public void setSequenceTargeting(SequenceTargeting sequenceTargeting) {
        this.sequenceTargeting = sequenceTargeting;
    }

    public SequenceTargeting getSequenceTargeting() {
        return sequenceTargeting;
    }
}