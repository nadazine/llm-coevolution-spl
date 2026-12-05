package jab.radar;

import jab.module.Radar;

public class LazyLock extends Radar {
    public LazyLock(Radar radar) {
        super(radar);
    }

    public void lock() {
        // Implementation for LazyLock
        System.out.println("Locking with LazyLock");
    }
}