package jab.module;
import jab.module.Module;

public class LazyLock implements Module{
	private Module module;
	public LazyLock(Module module) {
		this.module = module;
	}
	@Override
	public void update()
		{
			module.update();
		}
}