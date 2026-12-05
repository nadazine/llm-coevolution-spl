package jab;

import jab.module.BotTeamConfiguration;

import jab.core.SelectEnemy;

import jab.SelectEvent;

public class ClosestSelectEnemyModuleBot extends ModuleBot {

    private SelectEnemy ClosestSelectEnemy;

    public ClosestSelectEnemyModuleBot(Module module, BotTeamConfiguration botTeamConfiguration) {
        super(module, botTeamConfiguration);
        ClosestSelectEnemy = new ClosestSelectEnemy(module);
    }

    @Override
    public void onSelect(SelectEvent selectEvent) {
        super.onSelect(selectEvent);
        ClosestSelectEnemy.select(botTeamConfiguration.getBotTeam());
    }
}