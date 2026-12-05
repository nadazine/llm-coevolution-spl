public class ModuleBot extends Module { 
	SelectEnemy selectedSelectEnemy = new LeaderSelectEnemy(this); // Updated enemy selection to LeaderSelectEnemy 
	// Additional logic for incorporating LastScannedSelectEnemy could be added here if needed 
}