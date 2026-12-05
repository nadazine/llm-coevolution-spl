package jab.module;
import jab.module.Gun;

class MouseRadar extends Radar {
RadarOptions options;
public MouseRadar(Module m)
{
super(m.getModuleOptions());
}

@Override
public void initOptions() {
	// By reception.....
			 super.initOptions();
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
	g.setOptions(options);
	// implementation of enhanced lock-in strategy
}
}