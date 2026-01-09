package dungeon_manager.back.posable.trap;

import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.unit.Hero.Hero;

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

    @Override
    public boolean walkable(){
        return true;
    }

    public void resetCurrentCooldown(){
        this.currentCooldown = this.cooldown;
    }

    public void decreaseCurrentCooldown(){
        this.currentCooldown--;
    }

    public int attack(){
        if (currentCooldown == 0) {
            this.resetCurrentCooldown();
            this.isAttacking = true;
            return damage;
        } else {
            this.isAttacking = false;
            this.decreaseCurrentCooldown();
            return 0;
        }
    }

    public void act(){};

    @Override
    public abstract Trap copy();

    public void affect(Hero hero) {};

    @Override
    public void upgrade_value() {
        this.value = (int) (this.value*1.4);
    }
}
