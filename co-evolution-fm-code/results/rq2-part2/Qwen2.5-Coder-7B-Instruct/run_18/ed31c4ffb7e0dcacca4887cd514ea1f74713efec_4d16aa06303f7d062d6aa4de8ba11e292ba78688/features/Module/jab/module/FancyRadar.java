package jab.module;

public class FancyRadar implements Radar {
    private Module module;

    public FancyRadar(Module module) {
        this.module = module;
    }

    @Override
    public void activate() {
        // Logic for FancyRadar
    }
}