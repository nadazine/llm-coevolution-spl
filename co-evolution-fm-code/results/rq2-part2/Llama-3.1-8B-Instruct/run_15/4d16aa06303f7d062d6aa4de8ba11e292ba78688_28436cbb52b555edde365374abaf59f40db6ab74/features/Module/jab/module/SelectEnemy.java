package jab.module;

import java.util.Iterator;


public class SelectEnemy {

    private Module module;

    public SelectEnemy(Module module){
        this.module = module;
    }

    public void select() {
        Iterator<LastScannedSelectEnemy.SelectResult> iterator = getIterator(); 

        LastScannedSelectEnemy lastScannedSelectEnemy = new LastScannedSelectEnemy(module);
        lastScannedSelectEnemy.setIterator(iterator);
        lastScannedSelectEnemy.select(); 
        BotInfo selected = lastScannedSelectEnemy.getBotInfo();
        if (selected != null) {
            this.module.setSelectEnemy(this);
            module.enemy = selected;
        }

        Iterator<WeakestSelectEnemy.SelectResult> weeskIterator = getIterator();
        WeakestSelectEnemy weakestSelectEnemy = new WeakestSelectEnemy(module);
        weakestSelectEnemy.setIterator(weeskIterator);
        weakestSelectEnemy.select(); 
        BotInfo weakSelected = weakestSelectEnemy.getBotInfo();
        if (weakSelected != null) {
            this.module.setSelectEnemy(this);
            module.enemy = weakSelected;
        }

        Iterator<LeaderSelectEnemy.SelectResult> leaderIterator = getIterator();
        LeaderSelectEnemy leaderSelectEnemy = new LeaderSelectEnemy(module);
        leaderSelectEnemy.setIterator(leaderIterator);
        leaderSelectEnemy.select();
        BotInfo leaderSelected = leaderSelectEnemy.getBotInfo();
        if (leaderSelected != null) {
            this.module.setSelectEnemy(this);
            module.enemy = leaderSelected;
        }

    } 

    private Iterator<LastScannedSelectEnemy.SelectResult> getIterator() {
        // add iterator logic here 
        return null; 
    }

}
public static class SelectResult {

    private BotInfo selected;
    // Ignore other member
    }