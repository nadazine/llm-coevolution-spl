package jab;
import targeting.CircularTargeting;

public class ModuleBot extends Module {
    private CircularTargeting circularTargeting = new CircularTargeting(this);
    private SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
}