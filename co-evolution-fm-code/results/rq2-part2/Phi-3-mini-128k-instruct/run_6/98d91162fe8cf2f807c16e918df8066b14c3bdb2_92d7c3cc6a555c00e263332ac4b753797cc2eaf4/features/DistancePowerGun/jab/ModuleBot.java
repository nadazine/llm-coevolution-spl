package jab.item.gun;



public class DistancePowerGunModuleBot extends ModuleBot {

    private Gun DistancePowerGun;

    public DistancePowerGunModuleBot() {
        super();
        loadGun(new DistancePowerGun());
    }

    @Override
    protected void onBarrelSelected(String barrelName) {
        DistancePowerGun.adjustPowers();
    }

    @Override
    public void preFire() {
        // Custom logic before firing
    }
}