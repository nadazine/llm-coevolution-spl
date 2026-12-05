package jab;
import jab.targeting.AngularTargeting;
public class ModuleBot extends Module {
    Targeting selectedTargeting = new AngularTargeting(this);
}