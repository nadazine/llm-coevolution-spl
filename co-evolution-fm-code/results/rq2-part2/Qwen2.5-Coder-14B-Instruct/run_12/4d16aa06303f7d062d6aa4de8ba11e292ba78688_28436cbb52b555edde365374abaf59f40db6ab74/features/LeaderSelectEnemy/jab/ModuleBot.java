package jab;
import jab.selectEnemy.LeaderSelectEnemy;
import jab.module.Module;

public class ModuleBot extends Module {
    LeaderSelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        selectedSelectEnemy = new LeaderSelectEnemy(this);
    }
}