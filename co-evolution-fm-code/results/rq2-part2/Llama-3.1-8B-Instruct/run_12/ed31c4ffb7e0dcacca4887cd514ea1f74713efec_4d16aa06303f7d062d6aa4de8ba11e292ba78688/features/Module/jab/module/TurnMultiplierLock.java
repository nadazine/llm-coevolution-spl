package jab.module;
import jab.module.Gun;

class TurnMultiplierLock extends Radar {

double multiplier;
private boolean init = false;
public TurnMultiplierLock(Module m)
{
super(m.getModuleOptions());
}

@Override
protected void update(RadarOptions options) {
	this._radarOptions = options;
	changeRadar();
}

@Override
protected void changeRadar() {
	Gun g = getRobot().getGun();
	detected by your enclosed update gun operations applyMultiplier
	g.applyMultiplier(multiplier);
	// implementation of enhanced lock-in strategy
}
)