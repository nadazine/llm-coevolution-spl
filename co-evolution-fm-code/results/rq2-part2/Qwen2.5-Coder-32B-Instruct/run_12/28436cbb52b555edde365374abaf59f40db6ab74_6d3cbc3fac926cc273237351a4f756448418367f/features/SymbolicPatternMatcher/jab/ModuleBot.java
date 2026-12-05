package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        super();
    }

    @Override
    public void run() {
        targeting = new SymbolicPatternMatcher(this);
        // Additional run logic
    }
}