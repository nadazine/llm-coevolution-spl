package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Order;

public class ModuleBot extends Module {
    private SelectEnemy selectedSelectEnemy;
    private Movement selectedMovement;
    private Gun selectedGun;
    private Radar selectedRadar;
    private Targeting selectedTargeting;
    private SelectEnemy lastScannedSelectEnemy = new LastScannedSelectEnemy(this);
    private NoMovement noMovement = new NoMovement(this);
    private KeyboardMovement keyboardMovement = new KeyboardMovement(this);
    private ClosestSelectEnemy closestSelectEnemy = new ClosestSelectEnemy(this);
    private TurnMultiplierLock turnMultiplierLock = new TurnMultiplierLock(this);
    private AngularTargeting angularTargeting = new AngularTargeting(this);
    private CircularTargeting circularTargeting = new CircularTargeting(this);
    private MaximumPowerGun maximumPowerGun = new MaximumPowerGun(this);
    private MouseClickGun mouseClickGun = new MouseClickGun(this);
    private MouseTargeting mouseTargeting = new MouseTargeting(this);
    private PercentageRadar percentageRadar = new PercentageRadar(this);
    private Targeting targeting = new Targeting(this);
    private NoTargeting noTargeting = new NoTargeting(this);

    public ModuleBot() {
        this.selectedSelectEnemy = lastScannedSelectEnemy;
        this.selectedGun = maximumPowerGun;
        this.selectedRadar = angularTargeting;
        this.selectedTargeting = targeting;
    }

    public Order generateOrder() {
        Order order = new Order();
        order.turns = selectedRadar.calculateTurns();
        order.power = selectedGun.calculatePower();
        order.distance = selectedTargeting.calculateDistance();
        order.selectEnemy = selectedSelectEnemy enemy;
        if (order.selectEnemy == null);
        order.selectEnemy.select();
        order.movement = keyboardMovement.calculateMovement();
        if (order.movement == null);
        order.movement.move();
        return order;
    }

    public void updateBotInfo(BotInfo botInfo) {
        selectedSelectEnemy.updateBotInfo(botInfo);
        bot.botsInfo.putAll(botInfo.getValue());
    }

    public void scanEnemy() {
        if (! battalion.isEmpty()) {
            selectedSelectEnemy.scanEnemy();
        }
    }

    public void updateEnemy(BotInfoEnemy botInfoEnemy) {
        selectedgun.updateEnemy(botInfoEnemy);
    }

    public void move(Order order) {
        if (new Random().nextDouble() > 0.2) {
            selectedMovement.move(order);
        }

    }

    public void setMovement(Movement movement) {
        this.selectedMovement = movement;
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectedSelectEnemy = selectEnemy;
    }

    public void setRadar(Radar radar) {
        this.selectedRadar = radar;
    }

    public void setTargeting(Targeting targeting) {
        this.selectedTargeting = targeting;
    }

    public void setGun(Gun gun) {
        this.selectedGun = gun;
    }

    public void setRegistrationList(Set<BulletInfo> registrationList) {
        this.registrationList = registrationList;
    }

    public void run() {
        updateBotInfo(botInfo);
        selectedMovement.run();
    }
}