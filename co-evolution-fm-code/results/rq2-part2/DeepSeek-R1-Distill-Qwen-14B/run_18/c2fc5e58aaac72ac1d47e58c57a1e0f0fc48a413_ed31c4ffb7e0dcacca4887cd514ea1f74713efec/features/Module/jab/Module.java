package jab.module;

import java.util.HashMap;
import java.util.Map;

public class Module {
    
    Map<String, BotInfo> botsInfo = new HashMap<>();
    BotInfo enemy;
    SelectEnemy selectEnemy;
    Movement movement;
    Gun gun;
    Radar radar;
    Targeting targeting;
}