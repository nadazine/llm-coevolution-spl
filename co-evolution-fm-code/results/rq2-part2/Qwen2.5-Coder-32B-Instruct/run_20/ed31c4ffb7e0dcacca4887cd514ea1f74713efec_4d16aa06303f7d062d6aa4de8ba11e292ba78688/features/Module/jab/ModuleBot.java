package jab;

public class ModuleBot extends Module {
    // Radar and targeting are abstracted into fields to support different types.
    private Radar selectedRadar;
    private Targeting selectedTargeting;
    private Movement selectedMovement;
    private Gun selectedGun;
    private SelectEnemy selectedSelectEnemy;
    private Special selectedSpecial;
    private Part selectedPart;

    public ModuleBot() {
        // Example initialization, assuming radar selection based on some condition or configuration.
        String radarType = "SpinningRadar"; // This should be dynamic based on the feature selection.
        switch (radarType) {
            case "SpinningRadar":
                selectedRadar = new SpinningRadar(this);
                break;
            case "TheInfinityLockRadar":
                selectedRadar = new TheInfinityLockRadar(this);
                break;
            case "WidthLock":
                selectedRadar = new WidthLock(this);
                break;
            case "TurnMultiplierLock":
                selectedRadar = new TurnMultiplierLock(this);
                break;
            case "LazyLock":
                selectedRadar = new LazyLock(this);
                break;
            case "SpotlightLock":
                selectedRadar = new SpotlightLock(this);
                break;
            case "FancyRadar":
                selectedRadar = new FancyRadar(this);
                break;
            case "FactorLock":
                selectedRadar = new FactorLock(this);
                break;
            default:
                selectedRadar = new SpinningRadar(this);
                break;
        }

        // Assuming the rest of the components are also dynamically selected.
        String targetingType = "LinearTargeting"; // Example default targeting.
        switch (targetingType) {
            case "HeadOnTargeting":
                selectedTargeting = new HeadOnTargeting(this);
                break;
            case "LinearTargeting":
                selectedTargeting = new LinearTargeting(this);
                break;
            case "MouseTargeting":
                selectedTargeting = new MouseTargeting(this);
                break;
            default:
                selectedTargeting = new LinearTargeting(this);
                break;
        }

        String movementType = "KeyboardMovement"; // Example default movement.
        switch (movementType) {
            case "KeyboardMovement":
                selectedMovement = new KeyboardMovement(this);
                break;
            case "MouseMovement":
                selectedMovement = new MouseMovement(this);
                break;
            case "NoMovement":
                selectedMovement = new NoMovement(this);
                break;
            default:
                selectedMovement = new KeyboardMovement(this);
                break;
        }

        String gunType = "MaximumPowerGun"; // Example default gun.
        switch (gunType) {
            case "CeaseFireGun":
                selectedGun = new CeaseFireGun(this);
                break;
            case "MaximumPowerGun":
                selectedGun = new MaximumPowerGun(this);
                break;
            case "MouseClickGun":
                selectedGun = new MouseClickGun(this);
                break;
            default:
                selectedGun = new MaximumPowerGun(this);
                break;
        }

        String selectEnemyType = "ClosestSelectEnemy"; // Example default select enemy.
        switch (selectEnemyType) {
            case "ClosestSelectEnemy":
                selectedSelectEnemy = new ClosestSelectEnemy(this);
                break;
            case "StrongestSelectEnemy":
                selectedSelectEnemy = new StrongestSelectEnemy(this);
                break;
            case "WeakestSelectEnemy":
                selectedSelectEnemy = new WeakestSelectEnemy(this);
                break;
            default:
                selectedSelectEnemy = new ClosestSelectEnemy(this);
                break;
        }

        selectedSpecial = new Special(this);
        selectedPart = new Part(this);
    }

    // Getters for each component.
    public Radar getSelectedRadar() {
        return selectedRadar;
    }

    public Targeting getSelectedTargeting() {
        return selectedTargeting;
    }

    public Movement getSelectedMovement() {
        return selectedMovement;
    }

    public Gun getSelectedGun() {
        return selectedGun;
    }

    public SelectEnemy getSelectedSelectEnemy() {
        return selectedSelectEnemy;
    }

    public Special getSelectedSpecial() {
        return selectedSpecial;
    }

    public Part getSelectedPart() {
        return selectedPart;
    }
}