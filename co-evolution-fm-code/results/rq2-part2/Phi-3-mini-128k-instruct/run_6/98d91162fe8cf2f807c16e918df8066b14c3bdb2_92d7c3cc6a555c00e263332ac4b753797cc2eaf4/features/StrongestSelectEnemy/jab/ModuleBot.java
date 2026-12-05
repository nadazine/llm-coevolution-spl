package jab;

public class StrongestSelectEnemyModuleBot extends ModuleBot {

    private StrongestSelectEnemy strongestSelectEnemy;

    public StrongestSelectEnemyModuleBot(Module module) {
        super(module);
        strongestSelectEnemy = new StrongestSelectEnemy(module.getBotTeamConfiguration());
    }

    @Override
    public void preFire() {
        strongestSelectEnemy.preFire();
    }
}