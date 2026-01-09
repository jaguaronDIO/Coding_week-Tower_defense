package dungeon_manager.back.posable.turret;

import dungeon_manager.back.posable.Posable;
import dungeon_manager.front.Drawer;
import dungeon_manager.back.unit.Hero.Hero;


public abstract class Turret extends Posable {

    protected int range;
    protected int damage;
    protected int attackCooldown;
    protected boolean active;
    protected int atkRange;
    protected int direction; //-1 si en a pas; sinon les directions usuelles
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

    public int getDirection() {
        return direction;
    }
    public void setDirection(int direction) {}

    public void setAtkRange(int atkRange) {
        this.atkRange = atkRange;
    }

    public int getAtkRange() {
        return atkRange;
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
            this.isAttacking = true;
            return damage;
        } else {
            this.currentCooldown -= 1;
            this.isAttacking = false;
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

    @Override
    public void upgrade_value() {
        this.value = (int) (value*1.4);
    }

}

