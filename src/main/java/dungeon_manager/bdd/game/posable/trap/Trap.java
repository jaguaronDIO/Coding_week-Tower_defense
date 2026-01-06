package main.java.dungeon_manager.bdd.game.posable.trap;

import main.java.dungeon_manager.bdd.game.posable.Posable;

public abstract class Trap extends Posable {

    public int damage;

    @Override
    public boolean crossable() {
        return true;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    public abstract int sell();

    public boolean walkable(){
        return true;
    }
}
