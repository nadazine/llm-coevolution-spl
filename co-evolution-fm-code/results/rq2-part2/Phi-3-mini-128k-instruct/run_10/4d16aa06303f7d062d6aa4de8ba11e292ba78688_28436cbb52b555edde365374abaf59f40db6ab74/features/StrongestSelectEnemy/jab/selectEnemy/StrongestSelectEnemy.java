public class StrongestSelectEnemy extends SelectEnemy { 
  public StrongestSelectEnemy(Module bot) { 
    super(bot); 
  } 
  public void select() { 
    Iterator<BotInfo> iterator = bot.botsInfo.values().iterator(); 
    BotInfo selected = null; 
    int maxHealth = Integer.MIN_VALUE; 
    while (iterator.hasNext()) { 
      BotInfo e = iterator.next(); 
      if ((! e.teammate) && maxHealth < e.health) { 
        selected = e; 
        maxHealth = e.health; 
      } 
    } 
    bot.enemy = selected; 
  } 
}