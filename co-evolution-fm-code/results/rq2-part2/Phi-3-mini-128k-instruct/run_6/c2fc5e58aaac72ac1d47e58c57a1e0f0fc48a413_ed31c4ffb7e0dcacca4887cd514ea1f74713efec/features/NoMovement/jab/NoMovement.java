package jab.movement;
import jab.module.BotInfo;
import jab.Module;
import java.util.List;
public class NoMovement extends Module {
    public NoMovement(Module bot) {
        super(bot);
    }
    public void enter() {
        bot.setPursuing(false);
        bot.setMoving(false);
        bot.setTarget(null);
    }
    public void exit() {
        bot.setPursuing(true);
        bot.setMoving(true);
    }
    public void enterConsequently(List<BotInfo> aliens) {
        enter();
    }
    public void select() {}
}