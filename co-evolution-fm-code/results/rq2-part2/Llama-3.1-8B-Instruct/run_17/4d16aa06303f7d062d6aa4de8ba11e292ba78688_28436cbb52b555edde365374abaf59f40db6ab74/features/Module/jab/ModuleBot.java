package jab;

public class ModuleBot extends Module {

    private Gun gun;
    private SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
    private Targeting targeting;

    public ModuleBot() {
        setSelectEnemy(selectedSelectEnemy);
    }

    // Remove setSelectEnemy overridden to use LastScannedSelectEnemy