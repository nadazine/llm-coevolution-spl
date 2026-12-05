package jab.targeting;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class PredictiveTargeting extends Targeting {

    public PredictiveTargeting(Module bot) {
        super(bot);
    }

    // after adding GuessFactorTargeting there might be some updates needed in PredictiveTargeting.
    // This comment shows that it might not have updated in the code yet, which is not included here.