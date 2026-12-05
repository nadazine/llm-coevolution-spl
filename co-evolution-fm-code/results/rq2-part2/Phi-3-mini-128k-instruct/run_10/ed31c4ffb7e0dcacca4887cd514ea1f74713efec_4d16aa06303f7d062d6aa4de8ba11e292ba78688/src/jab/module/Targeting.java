import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public abstract class Targeting extends Module {
    
    @Override
    public String toString() {
        return String.format("  Bot targets with %s", getTargetType());
    }
    public abstract String getTargetType();
    protected abstract boolean spawnTarget();
}