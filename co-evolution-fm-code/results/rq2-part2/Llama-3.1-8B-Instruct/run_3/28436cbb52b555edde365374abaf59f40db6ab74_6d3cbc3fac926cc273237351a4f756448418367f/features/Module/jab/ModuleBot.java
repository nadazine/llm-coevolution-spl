package jab;

public class ModuleBot extends Module {

    private Module module = new Module();

    private SelectEnemy selectEnemy = new LastScannedSelectEnemy(this)
    
    private Targeting targeting = new MouseTargeting(this);

    private Movement movement = new NoMovement();

    public ModuleBot() {
        this.module = new Module();
        this.selectEnemy = new LastScannedSelectEnemy(this);
        this.targeting = new MouseTargeting(this);
        this.movement = new NoMovement();
    }

    public void run() {
        moduleीफassistant{