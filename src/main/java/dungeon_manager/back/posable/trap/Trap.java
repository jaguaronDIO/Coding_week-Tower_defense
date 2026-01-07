package main.java.dungeon_manager.back.posable.trap;

import main.java.dungeon_manager.back.posable.Posable;

public abstract class Trap extends Posable {

    protected int damage;
    public int cooldown;
    private int currentCooldown;

    public Trap(int max_level) {
        super(max_level);
    }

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

    public void resetCurrentCooldown(){
        this.currentCooldown = this.cooldown;
    }
    public int act(){
        if (currentCooldown == 0) {
            this.resetCurrentCooldown();
            return damage;
        } else {
            this.currentCooldown -= 1;
            return 0;
        }
    }
}
