package features.GuessFactorTargeting.jab;

import features.GuessFactorTargeting.jab.targeting.GuessFactorTargeting;
import features.Module/jab.Module;

public class ModuleBot extends Module {
    Targeting targeting = new GuessFactorTargeting(this);
}