package jab.gun;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public int getPower() {
        // Calculate power based on distance to enemy
        return power;
    }

}