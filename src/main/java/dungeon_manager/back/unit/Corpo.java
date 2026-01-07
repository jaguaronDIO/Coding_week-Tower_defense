package main.java.dungeon_manager.back.unit;

import main.java.dungeon_manager.back.movement.ShortestPathStrategy;
import main.java.dungeon_manager.front.Drawer;

public class Corpo extends Hero {

    public Corpo(String type, int[] position) {
        super(type, position);
        super.damage = 20;
        super.health = 100;
        super.damageToBase = 1;
        super.depCooldown = 3;
        super.value = 5;
        super.range = 10;
        super.movementStrategy = new ShortestPathStrategy();
    }


    public void accept(Drawer drawer) {
        drawer.drawCorpo(this, this.getPosition()[0] ,this.getPosition()[1]);
    }
}
