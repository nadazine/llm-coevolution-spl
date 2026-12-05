package jab.gun;
import jab.module.Module;
import jab.module.Radar;
import jab.module.Target;
import jab.module.Gun;

class CeaseFireGun extends Gun {
	// updated to handle various  new radar settings
	public CeaseFireGun(Module m){
		super(m.getModuleOptions());
	}
	@Override
public void action() {
	Radar r = getModule().getRadar();
	if((r instanceof TheInfinityLockRadar)||(r instanceof WidthLock)||(r instanceof FactorLock)){
		// implementation of enhanced lock-in strategy
	}
	else if((r instanceof TurnMultiplierLock)||(r instanceof LazyLock)||(r instanceof SpotlightLock)){
		// implementation of enhanced lock-in strategy
	}
	extelse{
		// implementation of enhanced lock-in strategy
	}
}