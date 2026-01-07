package main.java.dungeon_manager.back.unit;

import java.util.ArrayList;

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
        super.movements = new ArrayList<>();
    }

    @Override
    public Unit copy() {
        Corpo corpo = new Corpo(this.type, this.position);
        corpo.movements = new ArrayList<int[]>(this.movements.size());
        corpo.movements.addAll(this.movements);
        corpo.currentMovement = currentMovement;
        corpo.inCombat = false;
        return corpo;
    }

    @Override
    public void accept(Drawer drawer) {
        drawer.drawCorpo(this, this.getPosition()[0] ,this.getPosition()[1]);
    }
}
