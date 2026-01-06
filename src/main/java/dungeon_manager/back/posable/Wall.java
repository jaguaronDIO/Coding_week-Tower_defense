package main.java.dungeon_manager.back.posable;

public class Wall extends Posable {

    public Wall() {
        super.value = 15;
    }

    @Override
    public int sell() {
        return Math.toIntExact(Math.round(value * 0.9));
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

    public Posable copy(){
        return new Wall();
    }
}
