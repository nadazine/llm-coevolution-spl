package jab.module;
import jab.module.Module;

public class PublicRadarMove extends RadarMove {
	private Module module;
	public PublicRadarMove(Module module) {
		this.module = module;
	}
	@Override
	public void apply() {
		module.addRadarMove(PublicRadarMove Investors.NoVelocityPass(this));
	}
}