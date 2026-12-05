package jab;

public class ModuleBot extends Module {
    // Targeting feature implementation
    public Targeting targeting = new NoTargeting(this);
}