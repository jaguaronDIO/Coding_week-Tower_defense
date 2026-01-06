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

    public abstract int sell();

    public abstract int level_up();

    public abstract boolean crossable();

    public abstract boolean walkable();

    public abstract void accept(Drawer drawer);
}
