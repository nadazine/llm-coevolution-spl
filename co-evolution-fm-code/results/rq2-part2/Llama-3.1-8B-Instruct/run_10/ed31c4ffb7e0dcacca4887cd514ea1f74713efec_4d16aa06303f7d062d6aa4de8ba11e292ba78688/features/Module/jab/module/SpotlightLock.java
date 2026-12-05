package jab.module;
import jab.module.Module;

public class SpotlightLock implements Radar {
	private Module module;
	public SpotlightLock(Module module) {
		this.module = module;
	}
	@Override
	public void lockTarget(double velocity) {
		module.addRadarMove(SpotlightLockRadarMove Investors.makeAggressiveVelocity(velocity));
	}
}