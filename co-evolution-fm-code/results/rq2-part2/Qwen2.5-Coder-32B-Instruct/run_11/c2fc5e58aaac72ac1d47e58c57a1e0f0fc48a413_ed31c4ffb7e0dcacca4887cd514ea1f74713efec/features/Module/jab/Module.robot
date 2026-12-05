package jab;

import robocode.AdvancedRobot;
import jab.module.*;

/**
 * The superclass for all bot modules.
 */
public class Module extends AdvancedRobot {
    BotInfo bot;
    Radar radar;
    Targeting targeting;
    Movement movement;
    Gun gun;
    SelectEnemy selectEnemy;
    Special special;

    public Module() {
        bot = new BotInfo(this);
        radar = new Radar(this);
        targeting = new Targeting(this);
        movement = new Movement(this);
        gun = new Gun(this);
        selectEnemy = new SelectEnemy(this);
        special = new Special(this);
    }
}