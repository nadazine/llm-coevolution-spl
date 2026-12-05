package jab.module;
import jab.module.Gun;

public class TheInfinityLockRadar extends Radar {

private RadarOptions _radarOptions;
private boolean init = false;
public TheInfinityLockRadar(Module m)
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
	detected by your enclosed update gun operations
	g.setOptions(_radarOptions);
	// implementation of enhanced lock-in strategy
}

public RadarOptions getRadarOptions() {return this._radarOptions;}
public boolean isInitialised(){return init;}
)