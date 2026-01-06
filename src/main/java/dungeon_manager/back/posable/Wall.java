package main.java.dungeon_manager.back.posable;

import main.java.dungeon_manager.front.Drawer;

public class Wall extends Posable {

    public Wall() {
        super.value = 15;
    }

    @Override
    public int sell() {
        return Math.toIntExact(Math.round(value * 0.9));
    }

    @Override
    public int level_up() {
        return 0;
    }

    @Override
    public boolean crossable() {
        return false;
    }

    @Override
    public boolean walkable() {
        return false;
    }

    @Override
    public void accept(Drawer drawer) {
        drawer.drawWall(this, this.getPosition()[0] ,this.getPosition()[1]);
    }
}
