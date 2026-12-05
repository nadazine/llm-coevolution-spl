package jab.module;
import jab.module.Module;

public class FactorLock implements Module{
	private Module module;
	public FactorLock(Module module) {
		this.module = module;
	}
	@Override
	public void update()
		{
			module.update();
		}
}