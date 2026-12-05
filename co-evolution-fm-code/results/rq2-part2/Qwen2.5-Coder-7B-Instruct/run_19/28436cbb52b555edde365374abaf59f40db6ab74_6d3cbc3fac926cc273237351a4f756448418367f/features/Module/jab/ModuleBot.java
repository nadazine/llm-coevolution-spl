package jab;

public class ModuleBot {
	private SelectEnemy selectedSelectEnemy;
	private Targeting currentTargeting;
	private Movement currentMovement;

	public ModuleBot() {
		// Default targeting
		this.currentTargeting = new HeadOnTargeting(this);
		// Default movement
		this.currentMovement = new NoMovement(this);
	}

	public void setTargeting(String targetType) {
		switch (targetType) {
			case "CircularTargeting":
				this.currentTargeting = new CircularTargeting(this);
				break;
			case "PredictiveTargeting":
				this.currentTargeting = new PredictiveTargeting(this);
				break;
			case "NoTargeting":
				this.currentTargeting = new NoTargeting(this);
				break;
			case "AngularTargeting":
				this.currentTargeting = new AngularTargeting(this);
				break;
			case "SymbolicPatternMatcher":
				this.currentTargeting = new SymbolicPatternMatcher(this);
				break;
			case "PatternMatching":
				this.currentTargeting = new PatternMatching(this);
				break;
			case "PatternMatchingGun":
				this.currentTargeting = new PatternMatchingGun(this);
				break;
			case "BulletShielding":
				this.currentTargeting = new BulletShielding(this);
				break;
			case "AreaTargeting":
				this.currentTargeting = new AreaTargeting(this);
				break;
			default:
				this.currentTargeting = new HeadOnTargeting(this);
		}
	}

	public void setMovement(String movementType) {
		switch (movementType) {
			case "NoMovement":
				this.currentMovement = new NoMovement(this);
				break;
			// Additional movement cases can be added here
			default:
				this.currentMovement = new NoMovement(this);
		}
	}

	public void updateTarget() {
		this.currentTargeting.target();
	}

	public void updateMovement() {
		this.currentMovement.move();
	}

	// Other methods can be added as needed
}