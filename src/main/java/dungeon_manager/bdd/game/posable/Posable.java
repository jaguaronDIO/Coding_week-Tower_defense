package main.java.dungeon_manager.bdd.game.posable;

public abstract class Posable {

    public int value;
    public int max_level;
    public int level;

    public abstract int sell();

    public abstract int level_up();

    public abstract boolean crossable();

    public abstract boolean walkable();


}
