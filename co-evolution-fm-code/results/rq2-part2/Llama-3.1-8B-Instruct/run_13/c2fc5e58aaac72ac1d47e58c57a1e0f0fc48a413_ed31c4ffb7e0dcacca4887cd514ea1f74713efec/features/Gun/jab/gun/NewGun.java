package jab.gun;
import jab.module.Gun;
import jab.module.Module;

public class CeaseFireGun extends Gun {
    @Override
    public void fire() {
        // Implement the cease fire strategy
    }

    @Override
    public String toString() {
        return "Cease Fire Gun Strategy";
    }
}