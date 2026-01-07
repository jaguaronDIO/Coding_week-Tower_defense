package main.java.dungeon_manager.back.posable;

import main.java.dungeon_manager.front.Drawer;

public abstract class Posable {

    public int value;
    public int max_level;
    public int level;
    public int[] position;
    protected boolean sold;


    public int[]  getPosition() {
        return position;
    }
    public void setPosition(int[] position) {
        this.position = position;
    }
    public int[] getUnitPosition() {
        int[] unitPos = new int[2];
        unitPos[0] = this.position[0] * 5 + 2 ;
        unitPos[1] = this.position[1] * 5 + 2 ; // TODO: remplacer par variable statique
        return unitPos;
    }

    public Posable(int max_level){
        this.max_level = max_level;
        this.level = 1;
        this.sold = false;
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

    public boolean isSold(){
        return sold;
    }

    public abstract int sell();

    public abstract int upgrade();

    public abstract boolean crossable();

    public abstract boolean walkable();

    public abstract void accept(Drawer drawer);

    public abstract Posable copy();
}
