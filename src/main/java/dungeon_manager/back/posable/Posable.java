package main.java.dungeon_manager.back.posable;

import main.java.dungeon_manager.front.Drawer;

public abstract class Posable {

    protected int value;
    protected int max_level;
    protected int level;
    protected int[] position;

    public Posable(int max_level){
        this.max_level = max_level;
        this.level = 1;
    }

    public int[]  getPosition() {
        return position;
    }
    public void setPosition(int[] position) {
        this.position = position;
    }

    public abstract String getName();

    public int getLevel(){
        return level;
    }

    public void setLevel(int level){
        this.level = level;
    }

    public int getMaxLevel(){
        return max_level;
    }

    public void setMaxLevel(int max_level){
        this.max_level = max_level;
    }

    public int getValue(){
        return value;
    }

    public abstract int sell();

    public abstract int upgrade();

    public abstract boolean crossable();

    public abstract boolean walkable();

    public abstract void accept(Drawer drawer);
}
