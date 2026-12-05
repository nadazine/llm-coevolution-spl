package jab;
import jab.targeting.PredictiveTargeting;
public class ModuleBot extends Module {
    Targeting selectedTargeting = new PredictiveTargeting(this);
}