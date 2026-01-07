package main.java.dungeon_manager.back.posable.turret;

import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.front.Drawer;

public abstract class Turret extends Posable {

    public int range;
    public int damage;
    public int attackCooldown;
    public boolean active;

    @Override
    public boolean crossable() {
        return false;
    }

    @Override
    public boolean walkable() {
        return false;
    }

    public int getAttackCooldown() {
        return attackCooldown;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    public int getRange() {
        return range;
    }
    
    public void setRange(int range) {
        this.range = range;
    }

    public abstract void accept(Drawer drawer);
}

