package jab;
import targeting.AngularTargeting;

public class ModuleBot extends Module {
    private AngularTargeting angularTargeting = new AngularTargeting(this);
    private SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
}