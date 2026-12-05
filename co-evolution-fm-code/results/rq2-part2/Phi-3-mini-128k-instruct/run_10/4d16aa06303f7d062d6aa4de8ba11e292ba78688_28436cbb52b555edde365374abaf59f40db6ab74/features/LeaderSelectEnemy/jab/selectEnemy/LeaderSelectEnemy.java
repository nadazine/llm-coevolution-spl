public class LeaderSelectEnemy extends SelectEnemy { 
  public LeaderSelectEnemy(Module bot) { 
    super(bot); 
  } 
  public void select() { 
    BotInfo leader = findLeader(); 
    bot.enemy = leader; 
  } 
  private BotInfo findLeader() { 
    BotInfo leader = null; 
    Iterator<BotInfo> iterator = bot.botsInfo.values().iterator(); 
    while (iterator.hasNext()) { 
      BotInfo e = iterator.next(); 
      if (e.isLeaderBound && (leader == null || e.intelligence > leader.intelligence)) { 
        leader = e; 
      } 
    } 
    return leader; 
  } 
}