package jab.radar;

import jab.module.ObjectInfo;
import jab.module.Radars;

public class LazyLock extends Radars {

    public LazyLock(ObjectInfo ownInfo) {
        super(ownInfo);
    }

    // Implement Lazy Lock algorithm here
    public void lock(objectInfo targetInfo) {
        // Example: Delay locking until a condition is met
        if (shouldLock()) {
            lockTarget(targetInfo);
        }
    }

    private boolean shouldLock() {
        // Example: Simple condition
        return true;
    }

    private void lockTarget(objectInfo targetInfo) {
        // Implementation of lock
    }
}