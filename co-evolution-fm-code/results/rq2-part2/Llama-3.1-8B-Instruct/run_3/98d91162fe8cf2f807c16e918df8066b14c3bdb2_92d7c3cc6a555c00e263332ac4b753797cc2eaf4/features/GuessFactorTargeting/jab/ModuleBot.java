package jab;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new GuessFactorTargetingSelectEnemy(this);
}

package jab targeting;

public class GuessFactorTargetingSelectEnemy extends SelectEnemy {
    public GuessFactorTargetingSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // logic to select enemy based on guess factor targeting
    }
}