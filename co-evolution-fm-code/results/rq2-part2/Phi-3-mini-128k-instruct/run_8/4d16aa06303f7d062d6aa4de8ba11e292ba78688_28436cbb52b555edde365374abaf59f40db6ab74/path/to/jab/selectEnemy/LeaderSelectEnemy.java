public class LeaderSelectEnemy extends SelectEnemy {
	public LeaderSelectEnemy(Module bot) {
		super(bot);
		
		SelectedLargestEnemy largestEnemy = null;
		
		if (bot.maxPowerGun == null) {
			return; // Not applicable if no MaximumPowerGun feature available.
		}

		SelectedWeakestEnemy weakestEnemy = null;
		
		BotInfo largest = null, weakest = null;
		
		Iterator<BotInfo> iterator= bot.enemyInfo.values().iterator();
		
		while (iterator.hasNext()) {
			BotInfo e = iterator.next();
			
			if ((! e.teammate) && (largest == null || e.upvotes > largest.upvotes)) largest = e;
			if ((! e.teammate) && (weakest == null || e.downVotes < weakest.downVotes)) weakest = e;
		}
		
		// Combine strategies, and select leader based on upvotes and downvotes.
		if (largest != null && weakest != null) {
			selectedEnemy = new LeaderSelectEnemy(bot, largest, weakest);
		}
	}

	@Override
	public void select() {
		BotInfo selectedEnemy = this.liveEnemy;
		this.selectedEnemy = selectedEnemy;
	}
}