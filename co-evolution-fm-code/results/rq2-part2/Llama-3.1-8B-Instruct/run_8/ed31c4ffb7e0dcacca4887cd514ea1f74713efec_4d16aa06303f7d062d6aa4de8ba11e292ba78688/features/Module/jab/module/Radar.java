package jab.module;
import jab.Module;

public abstract class Radar {
	public void execute(Module bot) {
		// Switch case statement for different radar features
		switch (bot.radarFeature) {
			case 'MouseRadar':
				MouseRadar radar = new MouseRadar();
			tradar.execute(bot);
			break;
			case 'TheInfinityLockRadar':
				TheInfinityLockRadar radar2 = new TheInfinityLockRadar();
			radar2.execute(bot);
			break;
			case 'WidthLock':
				WidthLock radar3 = new WidthLock();
			radar3.execute(bot);
			break;
			case 'TurnMultiplierLock':
				TurnMultiplierLock radar4 = new TurnMultiplierLock();
			radar4.execute(bot);
			break;
			case 'LazyLock':
				LazyLock radar5 = new LazyLock();
			radar5.execute(bot);
			break;
			case 'SpotlightLock':
				SpotlightLock radar6 = new SpotlightLock();
			radar6.execute(bot);
			break;
			case 'FancyRadar':
				FancyRadar radar7 = new FancyRadar();
			radar7.execute(bot);
			break;
			case 'FactorLock':
				FactorLock radar8 = new FactorLock();
			radar8.execute(bot);
			break;
		}
	}
}