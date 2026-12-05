package jab.module;

/**
 * This class represents the Select Enemy feature
 */
public class SelectEnemy {

    private Module module;

    public SelectEnemy(Module module) {
        this.module = module;

    }

    public void select() {
        module.setEnemy(module.getBot().getGetAllianceSurrounds().nextBot()
    }
}