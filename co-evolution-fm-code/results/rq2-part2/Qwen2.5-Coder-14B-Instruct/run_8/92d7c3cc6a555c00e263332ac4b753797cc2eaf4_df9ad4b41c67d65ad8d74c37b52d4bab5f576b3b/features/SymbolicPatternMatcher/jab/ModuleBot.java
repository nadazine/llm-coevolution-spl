package jab;

import jab.module.Module;
import jab.targeting.SymbolicPatternMatcher;

public class ModuleBot extends Module {
    public SymbolicPatternMatcher symbolicPatternMatcher = new SymbolicPatternMatcher(this);
}