package main.java.dungeon_manager.bdd.game;

public abstract class Turret extends Posable{

    private int range;
    private int damage;
    private bool active;

    public Turret() {
        super.value = 30;
    }

    @override
    public int sell() {
        return Math.toIntExact(Math.round(value * 0.7));
    }


}
