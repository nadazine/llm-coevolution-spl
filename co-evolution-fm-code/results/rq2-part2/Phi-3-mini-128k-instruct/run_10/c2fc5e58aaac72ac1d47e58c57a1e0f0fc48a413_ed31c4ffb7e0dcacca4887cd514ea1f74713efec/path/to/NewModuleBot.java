package jab;

public class NewModuleBot extends Module {
    @Override
    public void setSelector(SelectEnemy selector) {
        selectedSelectEnemy = selector instanceof ClosestSelectEnemy ? new ClosestSelectEnemy(this) : null;
    }

    // assuming that NoMovement is not used in the Module class, and
    // No such field exists, the class remains unchanged for other features
}