package jab.gun;
import jab.module.Gun;
import jab.module.Module;

public class CeaseFireGun extends Gun {
    public CeaseFireGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        // Handle the cease fire strategy instead of no fire strategy
    }

    @Override
    public String toString() {
        return "Cease Fire Gun Strategy";
    }
}