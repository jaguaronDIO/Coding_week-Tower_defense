package main.java.dungeon_manager.back.posable;

import main.java.dungeon_manager.front.Drawer;

public abstract class Posable {

    public int value;
    public int max_level;
    public int level;
    public int[] position;


    public int[]  getPosition() {
        return position;
    }
    public void setPosition(int[] position) {
        this.position = position;
    }
    public int[] getUnitPosition() {
        int[] unitPos = new int[2];
        unitPos[0] = this.position[0] * 5 + 3 ;
        unitPos[1] = this.position[1] * 5 + 3 ; // TODO: remplacer par variable statique
        return unitPos;
    }
    public void setUnitPOsition(int[] position) {}

    public abstract int sell();

    public abstract int upgrade();

    public abstract boolean crossable();

    public abstract boolean walkable();

    public abstract void accept(Drawer drawer);
}
