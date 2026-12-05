package jab;

import javax.swing.Timer;
import jab.module.Module;
import jab.module.ModuleBot;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {

    private SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        super();
    }

    public void start() {
        super.start();
    }

    public void initialize() {
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
    }

    public void awake() {
        super.awake();
    }

    public void act() {
        selectedSelectEnemy.select();
    }

}