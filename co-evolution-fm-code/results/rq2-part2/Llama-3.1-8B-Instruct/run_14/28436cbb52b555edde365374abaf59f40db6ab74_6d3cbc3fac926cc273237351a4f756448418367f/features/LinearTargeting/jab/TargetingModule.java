package features.LinearTargeting.jab;
import jab.module.Module;
import jab.module.Targeting;

public class TargetingModule extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    public TargetingModule(Module bot) {
        super(bot);
        // Adding logic for the MouseTargeting feature
    }
    @Override
    public void modifyModule(Module bot) {
        // Implement modification logic for LinearTargeting feature
    }
}