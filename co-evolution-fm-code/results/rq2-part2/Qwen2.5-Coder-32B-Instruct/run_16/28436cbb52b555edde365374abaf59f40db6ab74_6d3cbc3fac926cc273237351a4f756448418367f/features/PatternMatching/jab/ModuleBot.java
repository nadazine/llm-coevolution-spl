package jab;
import jab.targeting.PatternMatching;
public class ModuleBot extends Module {
    Targeting selectedTargeting = new PatternMatching(this);
}