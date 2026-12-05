final BodInfoManager bodInfoManager;

public LeaderSelectEnemy(Module bot) {
    super(bot);
    this.bodInfoManager = bot.bodInfoManager;
}

public void select() {
// Select the body with the most distance to the inifinity if it exists and is not our team. If not, the target should be in our team and closest to the bot self.