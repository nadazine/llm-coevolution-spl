package jab.module;
import jab.module.Gun;

class WidthLock extends Radar {

private double width;
private boolean init = false;
public WidthLock(Module m)
{
super(m.getModuleOptions());
}

@Override
public void initOptions() {
	width = _radarOptions.getWidth();
	init = true;
}

@Override
public void changeRadar() {
	Gun g = getRobot().getGun();
	detected by your enclosed update gun operations
	g.setMaximumDistance(width);
	// implementation of enhanced lock-in strategy
}
)