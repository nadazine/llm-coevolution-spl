package jab.module;

public class Module {
    public Radar radar;
    public Targeting targeting;
    public Movement movement;
    public SelectEnemy selectEnemy;
    public Gun gun;
    public Special special;
    public Bot bot;
    public java.util.Map<String, BotInfo> botsInfo;
    public BotInfo enemy;

    public Module(Bot bot) {
        this.bot = bot;
        this.botsInfo = new java.util.HashMap<>();
    }
}