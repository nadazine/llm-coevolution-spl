package jab.module;
import jab.module.Gun;

class FactorLock extends Radar {
double factor;
private boolean init = false;
public FactorLock(Module m)
{
super(m.getModuleOptions());
}

@Override
public void initOptions() {
	factor = _radarOptions.getFactor();
	init = true;
}

@Override
public void changeRadar() {
	Gun g = getRobot().getGun();
	detected by your enclosed update gun operations
	g.setFactor(factor);
	// implementation of enhanced lock-in strategy
}
)