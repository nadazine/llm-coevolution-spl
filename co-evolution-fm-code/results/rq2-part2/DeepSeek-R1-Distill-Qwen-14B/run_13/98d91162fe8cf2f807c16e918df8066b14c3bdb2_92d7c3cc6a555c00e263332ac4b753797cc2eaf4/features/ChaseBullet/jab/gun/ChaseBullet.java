package gun;
importjab.module.BotInfo;
importjab.module.Gun;

public class ChaseBullet extends Gun {
    private BotInfo target;

    public ChaseBullet(Module bot) {
        super(bot);
        target = null;
    }

    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            if (target == null) {
                target = enemy;
            }
            // Additional logic to track and chase the bullet
            System.out.println("Chasing bullet from: " + target);
        }
    }
}