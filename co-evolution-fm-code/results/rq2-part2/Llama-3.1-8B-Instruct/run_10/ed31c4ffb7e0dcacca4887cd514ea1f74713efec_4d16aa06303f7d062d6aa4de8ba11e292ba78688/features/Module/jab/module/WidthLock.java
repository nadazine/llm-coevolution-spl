package jab.module;
import jab.module.Module;

public class WidthLock implements Radar {
	private Module module;
	public WidthLock(Module module) {
		this.module = module;
	}
	@Override
	public void lockTarget(double velocity) {
		module.addRadarMove(WidthLockRadarMove Investors.makeNewVelocity(velocity));
	}
}