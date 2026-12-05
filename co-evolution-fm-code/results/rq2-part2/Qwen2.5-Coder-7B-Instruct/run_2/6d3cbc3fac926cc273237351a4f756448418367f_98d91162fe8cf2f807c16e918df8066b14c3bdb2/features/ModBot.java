// ModBot.java
public class ModBot extends Module {
    private List<Feature> movementFeatures;

    public ModBot(List<Feature> selectedMovementFeatures) {
        this.movementFeatures = selectedMovementFeatures;
        this.movementFeatures.forEach(feature ->(feature instanceof Movement && move(((Movement) feature))));
    }

    private void move(Movement movement) {
        movement.move();
    }

def complimentaryActions() {
        for (Feature feature : this.movementFeatures) {
            if (feature instanceof SelectEnemy) {
                ((SelectEnemy) feature).select();
            }
        }
    }
}