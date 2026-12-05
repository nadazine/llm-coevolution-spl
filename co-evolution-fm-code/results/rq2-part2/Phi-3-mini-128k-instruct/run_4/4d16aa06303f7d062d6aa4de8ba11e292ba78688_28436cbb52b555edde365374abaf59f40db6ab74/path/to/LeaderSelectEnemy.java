public class LeaderSelectEnemy extends SelectEnemy { /* Implementation */ }

public class LeaderSelectEnemyModule extends ModuleBot { /* Implementation, setting LeaderSelectEnemy as selectEnemy */
  this.selectedSelectEnemy = new LeaderSelectEnemy(this);
}