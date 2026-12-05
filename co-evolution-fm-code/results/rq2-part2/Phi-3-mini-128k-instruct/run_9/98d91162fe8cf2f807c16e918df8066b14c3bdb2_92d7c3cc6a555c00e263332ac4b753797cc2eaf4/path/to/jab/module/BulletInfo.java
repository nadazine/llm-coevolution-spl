public class BulletInfo extends JabModule.BulletInfo {}

@Override
public void shoot() {}

private static final Weapon gun;

@Override
public void setWeapon(Weapon weapon) { gun = weapon; }

public Weapon getWeapon() { return gun; }

private double chancePerShot;}