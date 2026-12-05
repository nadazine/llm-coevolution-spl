package features.Movement;

import features.AreaTargeting.jab.targeting.AreaTargeting;
import features.BulletShielding.jab.targeting.BulletShielding;
import features.CeaseFireGun.jab.gun.CeaseFireGun;
import features.CircularTargeting.jab.targeting.CircularTargeting;
import features.FactorLock.jab.radar.FactorLock;
import features.FancyRadar.jab.radar.FancyRadar;
import features.HeadOnTargeting.jab.targeting.HeadOnTargeting;
import features.KeywordMovement.jab.movement.KeywordMovement;
import features.LastScannedSelectEnemy.jab.selectEnemy.LastScannedSelectEnemy;
import features.LazyLock.jab.radar.LazyLock;
import features.LeaderSelectEnemy.jab.selectEnemy.LeaderSelectEnemy;
import features.LinearTargeting.jab.targeting.LinearTargeting;
import features.MaximumPowerGun.jab.gun.MaximumPowerGun;
import features.MouseClickGun.jab.gun.MouseClickGun;
import features.MouseRadar.jab.radar.MouseRadar;
import features.MouseTargeting.jab.targeting.MouseTargeting;
import features.NoMovement.jab.movement.NoMovement;
import features.NoTargeting.jab.targeting.NoTargeting;
import features.PatternMatching.jab.targeting.PatternMatching;
import features.PatternMatchingGun.jab.targeting.PatternMatchingGun;
import features.PredictiveTargeting.jab.targeting.PredictiveTargeting;
import features.RandomTargeting.jab.targeting.RandomTargeting;
import features.SpinningRadar.jab.radar.SpinningRadar;
import features.SpotlightLock.jab.radar.SpotlightLock;
import features.StrongestSelectEnemy.jab.selectEnemy.StrongestSelectEnemy;
import features.SymbolicPatternMatcher.jab.targeting.SymbolicPatternMatcher;
import features.TheInfinityLockRadar.jab.radar.TheInfinityLockRadar;
import features.TurnMultiplierLock.jab.radar.TurnMultiplierLock;
import features.WeakestSelectEnemy.jab.selectEnemy.WeakestSelectEnemy;
import features.WidthLock.jab.radar.WidthLock;

public class ModuleBot {
    private AreaTargeting targeting;
    private BulletShielding bulletShielding;
    private CeaseFireGun firearm;
    private CircularTargeting circularTargeting;
    private FactorLock radar;
    private FancyRadar fancyRadar;
    private HeadOnTargeting headOn;
    private KeywordMovement movement;
    private LastScannedSelectEnemy selectEnemy;
    private LazyLock lazyLock;
    private LeaderSelectEnemy leaderSelect;
    private LinearTargeting linear;
    private MaximumPowerGun maxGun;
    private MouseClickGun clickGun;
    private MouseRadar mouseRadar;
    private MouseTargeting mouseTarget;
    private NoMovement noMovement;
    private NoTargeting noTarget;
    private PatternMatching patternMatching;
    private PatternMatchingGun patternGun;
    private PredictiveTargeting predictive;
    private RandomTargeting randomTarget;
    private SpinningRadar spinningRadar;
    private SpotlightLock spotlightLock;
    private StrongestSelectEnemy strongSelect;
    private SymbolicPatternMatcher symbolMatcher;
    private TheInfinityLockRadar infinityLock;
    private TurnMultiplierLock turnMultiplier;
    private WeakestSelectEnemy weakestSelect;
    private WidthLock widthLock;

    public ModuleBot() {
        // Initialize the movement features
    }

    public void setTargeting(AreaTargeting targeting) {
        this.targeting = targeting;
    }

    public void setBulletShielding(BulletShielding bulletShielding) {
        this.bulletShielding = bulletShielding;
    }

    public void setFirearm(CeaseFireGun firearm) {
        this.firearm = firearm;
    }

    public void setCircularTargeting(CircularTargeting circularTargeting) {
        this.circularTargeting = circularTargeting;
    }

    public void setRadar(FactorLock radar) {
        this.radar = radar;
    }

    public void setFancyRadar(FancyRadar fancyRadar) {
        this.fancyRadar = fancyRadar;
    }

    public void setHeadOn(HeadOnTargeting headOn) {
        this.headOn = headOn;
    }

    public void setMovement(KeywordMovement movement) {
        this.movement = movement;
    }

    public void setSelectEnemy(LastScannedSelectEnemy selectEnemy) {
        this.selectEnemy = selectEnemy;
    }

    public void setLazyLock(LazyLock lazyLock) {
        this.lazyLock = lazyLock;
    }

    public void setLeaderSelect(LeaderSelectEnemy leaderSelect) {
        this.leaderSelect = leaderSelect;
    }

    public void setLinear(LinearTargeting linear) {
        this.linear = linear;
    }

    public void setMaxGun(MaximumPowerGun maxGun) {
        this.maxGun = maxGun;
    }

    public void setClickGun(MouseClickGun clickGun) {
        this.clickGun = clickGun;
    }

    public void setMouseRadar(MouseRadar mouseRadar) {
        this.mouseRadar = mouseRadar;
    }

    public void setMouseTarget(MouseTargeting mouseTarget) {
        this.mouseTarget = mouseTarget;
    }

    public void setNoMovement(NoMovement noMovement) {
        this.noMovement = noMovement;
    }

    public void setNoTarget(NoTargeting noTarget) {
        this.noTarget = noTarget;
    }

    public void setPatternMatching(PatternMatching patternMatching) {
        this.patternMatching = patternMatching;
    }

    public void setPatternGun(PatternMatchingGun patternGun) {
        this.patternGun = patternGun;
    }

    public void setPredictive(PredictiveTargeting predictive) {
        this.predictive = predictive;
    }

    public void setRandomTarget(RandomTargeting randomTarget) {
        this.randomTarget = randomTarget;
    }

    public void setSpinningRadar(SpinningRadar spinningRadar) {
        this.spinningRadar = spinningRadar;
    }

    public void setSpotlightLock(SpotlightLock spotlightLock) {
        this.spotlightLock = spotlightLock;
    }

    public void setStrongSelect(StrongestSelectEnemy strongSelect) {
        this.strongSelect = strongSelect;
    }

    public void setSymbolMatcher(SymbolicPatternMatcher symbolMatcher) {
        this.symbolMatcher = symbolMatcher;
    }

    public void setInfinityLock(TheInfinityLockRadar infinityLock) {
        this.infinityLock = infinityLock;
    }

    public void setTurnMultiplier(TurnMultiplierLock turnMultiplier) {
        this.turnMultiplier = turnMultiplier;
    }

    public void setWeakestSelect(WeakestSelectEnemy weakestSelect) {
        this.weakestSelect = weakestSelect;
    }

    public void setWidthLock(WidthLock widthLock) {
        this.widthLock = widthLock;
    }
}