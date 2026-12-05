package jab.gun;

public class CeaseFireGun extends NotInGun {
    public CeaseFireGun(Module bot) {
        super(bot);
    }
    public void enter() {
        super.enter();
        bot.isCeasingFireGun = true;
        bot.isInGun = false;
        super.setPurpose(Purpose.CEASE_FIRING);
    }
    public void exit() {
        super.exit();
        bot.isCeasingFireGun = false;
        super.setPurpose(Purpose.EXECUTE);
    }
    public void enterConsequently(List<BotInfo> aliens) {
        enter();
    }
    public void select() {}
}