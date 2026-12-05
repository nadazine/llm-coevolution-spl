package jab.module;

public class LazyLock implements Radar {
    private Module module;

    public LazyLock(Module module) {
        this.module = module;
    }

    @Override
    public void activate() {
        // Logic for LazyLock
    }
}