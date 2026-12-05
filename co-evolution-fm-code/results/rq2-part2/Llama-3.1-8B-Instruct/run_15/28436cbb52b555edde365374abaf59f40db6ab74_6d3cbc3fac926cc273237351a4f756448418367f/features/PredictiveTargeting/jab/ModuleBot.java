package jab;
import targeting.PredictiveTargeting;

public class ModuleBot extends Module {
    private PredictiveTargeting predictiveTargeting = new PredictiveTargeting(this);
    private SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
}