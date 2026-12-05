package jab;
public class ModuleBot extends Module {
	SelectEnemy selectedSelectEnemy = new CloseSelectEnemy(this);
	GuessFactorTargeting selectedGuessFactorTargeting = new GuessFactorTargeting(this);
}



class GuessFactorTargeting {
	private ModuleBot bot;
	public GuessFactorTargeting(ModuleBot bot) {
		this.bot = bot;
	}
	public void target() {
		// implementation of GuessFactorTargeting
	}
}