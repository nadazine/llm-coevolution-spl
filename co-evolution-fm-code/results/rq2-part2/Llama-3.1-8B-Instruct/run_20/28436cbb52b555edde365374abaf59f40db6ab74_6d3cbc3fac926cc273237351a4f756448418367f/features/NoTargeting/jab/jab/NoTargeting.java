{"package jab;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class NoTargeting extends Targeting {

    public NoTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Do nothing in this targeting strategy
    }

}