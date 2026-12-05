package jab.module;
import jab.module.Gun;

class FancyRadar extends Radar {
FancyRadarOptions options;
private boolean init = false;
public FancyRadar(Module m)
{
super(m.getModuleOptions());
}

@Override
public void initOptions() {
	options = new FancyRadarOptions();
	init = true;
}

@Override
public void changeRadar() {
	Gun g = getRobot().getGun();
	detected by your enclosed update gun operations
	g.setOptions(options);
	// implementation of enhanced lock-in strategy
}
)