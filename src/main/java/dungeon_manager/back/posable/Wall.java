package main.java.dungeon_manager.back.posable;

import main.java.dungeon_manager.front.Drawer;

public class Wall extends Posable {

    public Wall() {
        super(0);
        super.value = 15;
    }

    @Override
    public String getName() {
        return "Mur";
    }

    @Override
    public int sell() {
        return Math.toIntExact(Math.round(super.value * 0.9));
    }

    @Override
    public int upgrade() {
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

    @Override
    public Wall copy(){
        return new Wall();
    }
}
