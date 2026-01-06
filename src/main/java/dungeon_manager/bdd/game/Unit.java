package main.java.dungeon_manager.bdd.game;

public abstract class Unit {

    public String type;
    public int value;
    public int x,y;
    public int health;
    public int damage, damageToBase;
    public int depCooldown;
    public int range;
    public int []position;


    public Unit(String type, int x, int y) {
        
        this.type = type;
        this.x = x;
        this.y = y;
    }

    public int[] getPosition() {
        return position;
    }

    public void setPosition(int[] position) {}

    public abstract void move();

    public abstract int get_damage();

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int get_damage_base(){
        return damageToBase;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public abstract void suffer(int damage);

    public int getvalue() {
        return value;
    }
}
