package jab.module;
import jab.module.Gun;

class LazyLock extends Radar {
boolean isLazy;
private boolean init = false;
public LazyLock(Module m)
{
super(m.getModuleOptions());
}

@Override
public void initOptions() {
	isLazy = _radarOptions.isLazy();
	init = true;
}

@Override
public void changeRadar() {
	if(isLazy) {
		Gun g = getRobot().getGun();
	detected by your enclosed update gun operations
	}
	// implementation of enhanced lock-in strategy
}
)