package jab.module;
import jab.module.Module;

public abstract class Targeting {

    protected Module bot;

    public Targeting(Module bot) {
        this.bot = bot;
    }

    public String selectTargets() {
		// To be implemented by child classes
		return "No Targeting";
    }

}