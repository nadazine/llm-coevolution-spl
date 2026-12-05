public class WeakestSelectEnemy extends SelectEnemy { 
  public WeakestSelectEnemy(Module bot) { 
    super(bot); 
  } 
  public void select() { 
    Iterator<BotInfo> iterator = bot.botsInfo.values().iterator(); 
    BotInfo selected = null; 
    int minHealth = Integer.MAX_VALUE; 
    while (iterator.hasNext()) { 
      BotInfo e = iterator.next(); 
      if ((! e.teammate) && minHealth > e.health) { 
        selected = e; 
        minHealth = e.health; 
      } 
    } 
    bot.enemy = selected; 
  } 
}