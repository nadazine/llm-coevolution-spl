package jab;

import jab.module.Module;
import jab.module.Targeting;

public class ModuleBot extends Module {

    private Targeting selectedTargeting;

    public ModuleBot() {
        // Default constructor
    }

    public void setTargeting(Targeting targeting) {
        this.selectedTargeting = targeting;
    }

    public void target() {
        if (selectedTargeting != null) {
            selectedTargeting.target();
        } else {
            System.out.println("No targeting strategy selected");
        }
    }
}