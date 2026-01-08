package main.java.dungeon_manager.back.unit.Monster;

import java.util.ArrayList;
import main.java.dungeon_manager.back.movement.ShortestPathStrategy;
import main.java.dungeon_manager.back.unit.Hero.Hero;
import main.java.dungeon_manager.back.unit.Unit;
import main.java.dungeon_manager.front.Drawer;

public class Sbire extends Monster {

    public Sbire(String type, int[] position) {
        super(type, position);
        super.damage = 20;
        super.health = 100;
        super.depCooldown = 3;
        super.range = 10;
    }

    @Override
    public Sbire copy() {
       return new Sbire(this.type, this.position);
    }


    public void accept(Drawer drawer) {
        drawer.drawSbire(this, this.getPosition()[0] ,this.getPosition()[1]);
    }
}
