package jab.module;

public class Module {

    private SelectEnemy selectEnemy;
    private Targeting targeting;

    public Module() {} 

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectEnemy = selectEnemy;
    }

    public SelectEnemy getSelectEnemy() {
        return selectEnemy;
    }

    public void setTargeting(Targeting targeting) {
        this.targeting = targeting;
    }

    public Targeting getTargeting() {
        return targeting;
    }

    public void setEnemy(BotInfo enemy) {
        this.enemy = enemy;
    }

    public BotInfo getEnemy() {
        return enemy;
    }

    private BotInfo enemy;