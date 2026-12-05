package com.robocode.ssagames.feature.AngularTargeting.jab;
import com.robocode.ssagames.feature.AngularTargeting.jab.targeting.AngularTargeting;
import com.robocode.ssagames.feature.AngularTargeting.jab.module.Module;
public class ModuleBot extends Module {
    private AngularTargeting angularTargeting;
    public ModuleBot() {
        angularTargeting = new AngularTargeting(this);
    }
    public void setFeature() {
        angularTargeting.target();
    }
}