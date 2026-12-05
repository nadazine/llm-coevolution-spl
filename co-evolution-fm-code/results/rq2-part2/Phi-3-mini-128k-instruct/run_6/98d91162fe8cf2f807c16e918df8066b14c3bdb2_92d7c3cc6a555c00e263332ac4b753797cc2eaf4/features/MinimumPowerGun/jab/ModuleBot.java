package jab.item.gun;

public class MinimumPowerGunModuleBot extends ModuleBot {

    private MinimumPowerGun minimumPowerGun;

    public MinimumPowerGunModuleBot() {
        super();
        loadGun(new MinimumPowerGun());
    }

    @Override
    protected void onBarrelSelected(String barrelName) {
        minimumPowerGun.onBarrelSelected();
    }
}