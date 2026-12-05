package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = null;

    public ModuleBot() {
        initSelectEnemy();
    }

    private void initSelectEnemy() {
        // Allow for selection of different enemy selection techniques
        SelectEnemyFactory factory = new SelectEnemyFactory(this);
        selectedSelectEnemy = factory.getSelectEnemy();
    }

    public void selectEnemy() {
        if (selectedSelectEnemy != null) {
            selectedSelectEnemy.select();
        }
    }

    public interface SelectEnemy {
        void select();
    }

    public class SelectEnemyFactory {
        private Module bot;

        public SelectEnemyFactory(Module bot) {
            this.bot = bot;
        }

        public SelectEnemy getSelectEnemy() {
            // For now, we'll simply instantiate a static class
            return new LeaderSelectEnemy(bot);
        }
    }
}