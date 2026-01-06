package main.java.dungeon_manager.back.unit;

public class Corpo extends Hero {

    public Corpo(String type, int[] position) {
        super(type, position);
        super.damage = 20;
        super.health = 100;
        super.damageToBase = 1;
        super.depCooldown = 3;
        super.value = 5;
        super.range = 10;
    }
}
