package jab.gun;

public class MaximumPowerGun extends Gun {
    public MaximumPowerGun() {
        super();
    }
    @Override
    public void shoot() {
        module.fire(1.0);
    }
}