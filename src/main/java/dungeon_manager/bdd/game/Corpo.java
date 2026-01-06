package main.java.dungeon_manager.bdd.game;

public class Corpo extends Unit {

    public Corpo(String type, int x, int y) {
        super(type, x, y);
        super.damage = 20;
        super.health = 100;
        super.damageToBase = 1;
        super.depCooldown = 3;
        super.value = 5;
        super.range = 10;
    }

    @Override
    public void move() {

    }

    @Override
    public int get_damage() {
        return 0;
    }

    @Override
    public void suffer(int damage) {

    }

    public int getDamage() {
        return damage;
    }
}
