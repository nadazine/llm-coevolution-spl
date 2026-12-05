package jab.module;
import jab.module.Module;

public class FancyRadar implements Radar {
	private Module module;
	public FancyRadar(Module module) {
		this.module = module;
	}
	@Override
	public void lockTarget(double velocity) {
		module.addRadarMove(FancyRadarMove Investors.investedVelocity(velocity));
	}
}