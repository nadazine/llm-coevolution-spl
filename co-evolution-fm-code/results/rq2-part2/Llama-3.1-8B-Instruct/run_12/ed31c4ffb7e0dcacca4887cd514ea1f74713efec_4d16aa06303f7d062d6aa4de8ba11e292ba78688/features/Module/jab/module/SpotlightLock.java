package jab.module;
import jab.module.Gun;

class SpotlightLock extends Radar {
private int spotlightAngle;
private boolean init = false;
public SpotlightLock(Module m)
{
super(m.getModuleOptions());
}

@Override
public void initOptions() {
	spotlightAngle = _radarOptions.getSpotlightAngle();
	init = true;
}

@Override
public void changeRadar() {
	Gun g = getRobot().getGun();
	detected by your enclosed update gun operations
	g.setSpotlightAngle(spotlightAngle);
	// implementation of enhanced lock-in strategy
}
)