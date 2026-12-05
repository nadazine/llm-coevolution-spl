package jab.module;
import jab.module.Module;

public class TheInfinityLockRadar implements Radar {
	private Module module;
	public TheInfinityLockRadar(Module module) {
		this.module = module;
	}
	@Override
	public void lockTarget(double velocity) {
		module.addRadarMove(TheInfinityLockRadarMove Investors.makeSmallIncrementInVelocity(velocity));
	}
}