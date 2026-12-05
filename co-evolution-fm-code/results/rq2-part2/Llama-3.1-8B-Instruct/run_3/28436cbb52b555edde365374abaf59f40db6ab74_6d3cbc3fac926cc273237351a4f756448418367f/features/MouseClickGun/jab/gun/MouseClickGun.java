package jab.gun;

/**
 * This class represents the Mouse Click Gun feature
 */
public class MouseClickGun extends Gun {

    public MouseClickGun(Module module) {
        super(module);
    }

    public void fire() {
        module.getModule().getGuns().fire(1, 0);
    }
}