package targeting;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public abstract class TargetingAlgorithm extends Targeting {

    public TargetingAlgorithm(Module bot) {
        super(bot);
    }

    public abstract void select();
}

// The updated ModuleBot.java in features/Module/jab
package jab;

public class ModuleBot extends Module {
    private Targeting targeting = new TargetingAlgorithm(this);
    private SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
}