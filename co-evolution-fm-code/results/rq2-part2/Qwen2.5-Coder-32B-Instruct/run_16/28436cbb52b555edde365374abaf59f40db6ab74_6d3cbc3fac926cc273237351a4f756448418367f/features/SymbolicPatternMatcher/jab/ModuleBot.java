package jab;
import jab.targeting.SymbolicPatternMatcher;
public class ModuleBot extends Module {
    Targeting selectedTargeting = new SymbolicPatternMatcher(this);
}