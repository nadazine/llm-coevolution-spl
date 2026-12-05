package jab;

import java.util.HashMap;

import java.util.Map;

public class ModuleBot extends Module {

    private Map<String, SelectEnemy> seleluother;

    private Map<String, Movement> movement;

    private Map<String, Gun> gun;

    public ModuleBot() {

        seleluother = new HashMap<>();

        movement = new HashMap<>();

        gun = new HashMap<>();

        seleluother.put("StrongestSelectEnemy", new StrongestSelectEnemy(this));

        seleluother.put("WeakestSelectEnemy", new WeakestSelectEnemy(this));

        seleluother.put("ClosestSelectEnemy", new ClosestSelectEnemy(this));

        movement.put("NoMovement", new NoMovement());

        movement.put("KeyboardMovement", new KeyboardMovement());

        gun.put("MaximumPowerGun", new MaximumPowerGun());

        gun.put("CeaseFireGun", new CeaseFireGun());

        gun.put("MouseClickGun", new MouseClickGun());

    }


    public void changeModule(String name) {

        // Logic to change the module

    }

}