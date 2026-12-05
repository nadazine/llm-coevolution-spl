public class BotInfo {
	...
	// New fields for LargestSelectEnemy
	private int upvotes;

	// New fields for WeakestSelectEnemy
	private int downVotes;

	public BotInfo(String name, boolean teammate, int upvotes, int downVotes) {
		name = name;
		teammate = teammate;
		this.upvotes = upvotes;
		this.downVotes = downVotes;
	}
	...
}