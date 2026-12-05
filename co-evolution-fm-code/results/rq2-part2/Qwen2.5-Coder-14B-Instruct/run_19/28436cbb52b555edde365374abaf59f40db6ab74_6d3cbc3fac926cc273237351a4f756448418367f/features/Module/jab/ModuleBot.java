package jab;

\import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import jab.targeting.CircularTargeting;
import jab.targeting.PredictiveTargeting;
import jab.targeting.RandomTargeting;
import jab.targeting.NoTargeting;
import jab.targeting.AngularTargeting;
import jab.targeting.SymbolicPatternMatcher;
import jab.targeting.PatternMatching;
import jab.targeting.PatternMatchingGun;
import jab.targeting.BulletShielding;
import jab.targeting.AreaTargeting;
import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.MouseTargeting;

public class ModuleBot extends Module {
    Targeting targeting;

    public ModuleBot() {
        selectTargeting();
    }

    private void selectTargeting() {
        // Selection logic for targeting, can be based on configuration or other criteria
        targeting = new HeadOnTargeting(this);
        // Add more logic to select other targeting types based on requirements
    }

    public void target() {
        targeting.target();
    }
}