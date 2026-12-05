package jab.targeting;
import jab.module.Module;
import jab.module.TurnMultiplier;
import jab.module.Targeting;
import jab.module.Gun;
import jab.module.Radar;

class MouseTargeting extends Targeting {
	// updated to handle various  new radar settings
	public MouseTargeting(Module m){
			 super(m.getModuleOptions());
	}
	public void action() {
		Radar r = getModule().getRadar();
	if((r instanceof TheInfinityLockRadar)||(r instanceof WidthLock)||(r instanceof FactorLock)){
		// implementation of enhanced lock-in strategy
	}
	else if ((r instanceof TurnMultiplierLock) || (r instanceof LazyLock) || (r instanceof SpotlightLock)) {
		// implementation of enhanced lock-in strategy
	}
	extelse {
		// implementation of enhanced lock-in strategy
	}
	return; 
}