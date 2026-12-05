package jab.radar;

public class SpinningRadar extends Radar {
    public void lock() {
        // Implement spinning lock logic
    }
}

public class Radar {
    public void lock() {
        throw new RuntimeException("Lock should be implemented in a specific type of radar");
    }
}

public abstract class AbstractRadar implements Radar {
    @Override
    public abstract void lock();
}

public interface Radar {
    void lock();
}