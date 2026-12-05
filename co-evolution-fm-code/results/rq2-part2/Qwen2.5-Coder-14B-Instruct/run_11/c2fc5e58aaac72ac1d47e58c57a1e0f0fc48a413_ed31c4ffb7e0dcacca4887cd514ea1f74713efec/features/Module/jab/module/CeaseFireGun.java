package jab.module;

public class CeaseFireGun implements Gun {
    @Override
    public void fire() {
        // No fire implementation
    }

    @Override
    public boolean canFire() {
        return false;
    }

    @Override
    public void setPower(double power) {
        // No power setting implementation
    }
}