package jab.gun;

public class NoFireGun extends Gun {
    public NoFireGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Do not fire
    }
}