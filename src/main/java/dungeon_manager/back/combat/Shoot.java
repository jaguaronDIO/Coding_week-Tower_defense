package dungeon_manager.back.combat;

import dungeon_manager.back.posable.turret.Turret;
import dungeon_manager.back.unit.Hero.Hero;

public class Shoot {
    public final Turret turret;
    public final Hero hero;

    public Shoot(Turret turret, Hero hero) {
        this.turret = turret;
        this.hero = hero;
    }
}
