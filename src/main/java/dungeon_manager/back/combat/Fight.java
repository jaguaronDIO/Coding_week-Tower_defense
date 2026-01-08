package dungeon_manager.back.combat;

import dungeon_manager.back.posable.turret.Turret;
import dungeon_manager.back.unit.Hero.Hero;
import dungeon_manager.back.unit.Monster.Monster;

public class Fight {
    public final Hero hero;
    public final Monster monster;

    public Fight(Monster monster, Hero hero) {
        this.monster = monster;
        this.hero = hero;
    }
}
