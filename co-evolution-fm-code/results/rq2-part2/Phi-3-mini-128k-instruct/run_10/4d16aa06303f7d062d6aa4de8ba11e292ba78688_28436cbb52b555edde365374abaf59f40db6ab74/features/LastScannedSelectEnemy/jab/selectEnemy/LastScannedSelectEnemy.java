public class LastScannedSelectEnemy extends SelectEnemy { 
  public LastScannedSelectEnemy(Module bot) { 
    super(bot); 
  } 
  public void select() { 
    BotInfo selected = bot.lastScannedEnemy; 
    bot.enemy = selected; 
  } 
}