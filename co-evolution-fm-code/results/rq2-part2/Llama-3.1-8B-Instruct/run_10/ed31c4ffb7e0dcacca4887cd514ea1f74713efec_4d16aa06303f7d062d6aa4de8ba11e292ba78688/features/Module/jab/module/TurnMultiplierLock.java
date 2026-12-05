package jab.module;
import jab.module.Module;

public class TurnMultiplierLock implements TurnMultiplier {
	private Module module;
	public TurnMultiplierLock(Module module) {
		this.module = module;
	}
	@Override
	public void setTurnMultiplier(double multiplier) {
		module.setTurnMultiplier(multiplier);
	}
}