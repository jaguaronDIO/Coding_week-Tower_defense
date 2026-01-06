package main.java.dungeon_manager.back.posable;

public abstract class Posable {

    public int value;
    public int max_level;
    public int level;

    public abstract int sell();

    public abstract int upgrade();

    public abstract boolean crossable();

    public abstract boolean walkable();

    public abstract Posable copy();
}
