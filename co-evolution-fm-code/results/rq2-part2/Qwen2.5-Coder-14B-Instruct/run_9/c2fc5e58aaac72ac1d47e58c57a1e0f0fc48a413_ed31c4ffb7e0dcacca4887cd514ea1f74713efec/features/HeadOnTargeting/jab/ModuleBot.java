package jab;

import jab.module.Targeting;

public class ModuleBot extends Module {
    Targeting selectedTargeting = new HeadOnTargeting(this);
}