package main.java.dungeon_manager.back.posable.turret;

import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.unit.Hero.Hero;
import main.java.dungeon_manager.front.Drawer;

public abstract class Turret extends Posable {

    protected int range;
    protected int damage;
    protected int attackCooldown;
    protected boolean active;
    private int currentCooldown;

    public Turret(int max_level) {
        super(max_level);
    }

    @Override
    public boolean crossable() {
        return false;
    }

    @Override
    public boolean walkable() {
        return false;
    }

    public void setAttackCooldown(int cooldown){
        this.attackCooldown = cooldown;
    }

    public int getAttackCooldown() {
        return attackCooldown;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    public void resetCurrentCooldown(){
        this.currentCooldown = this.attackCooldown;
    }

    public int attack(){
        if (currentCooldown == 0) {
            this.resetCurrentCooldown();
            return damage;
        } else {
            this.currentCooldown -= 1;
            return 0;
        }
    }

    public int getRange() {
        return range;
    }
    
    public void setRange(int range) {
        this.range = range;
    }

    public abstract void accept(Drawer drawer);

    public void affect(Hero hero) {};

    @Override
    public abstract Turret copy();
}

