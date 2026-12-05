import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class MouseTargeting extends Targeting {
    
    public MouseTargeting(Module bot) {
        super(bot);
        this.toStringStatement = ";  Bot targets with mouse. Bot height: