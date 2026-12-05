public class SelectEnemy extends Module { 

    LastScannedSelectEnemy lastScannedSelectEnemy; 
    LeaderSelectEnemy leaderSelect; 
    WeakestSelectEnemy weakestSelect; 
    
    public SelectEnemy(Module bot) { 
        super(bot); 
        lastScannedSelectEnemy = new LastScannedSelectEnemy(); 
        leaderSelect = new LeaderSelectEnemy(); 
        weakestSelect = new WeakestSelectEnemy(); 
    } 
    
    public void select() { 
        // Implement selection logic that now includes select based on 
        // last scanned, leader, and weakest enemy. This method now delegates selection
        // logic to the specific select methods of 'lastScannedSelectEnemy', 'leaderSelect', and 'weakestSelect'. 
        selectBasedOnLastScanned = lastScannedSelectEnemy.select(); 
        if (! selectBasedOnLastScanned) selectBasedOnLeader = leaderSelect.select(); 
        if (! selectBasedOnLeader) selectBasedOnWeakest = weakestSelect.select(); 
        // default enemy reference assignment based on selection results. 
    } 
    // Additional logic or methods as necessary. 

    private boolean selectBasedOnLastScanned; 
    private boolean selectBasedOnLeader; 
    private boolean selectBasedOnWeakest; 
    
    // Methods for LastScannedSelectEnemy, LeaderSelectEnemy, and WeakestSelectEnemy selection logic.
    
}