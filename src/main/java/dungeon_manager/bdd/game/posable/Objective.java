package main.java.dungeon_manager.bdd.game.posable;

public class Objective extends Posable {

    private String type;

    public Objective(String type){
        this.type = type;
        super.value = -1;
    }
    @Override
    public int sell() {
        return value;
    }

    @Override
    public int level_up() {
        return 0;
    }

    @Override
    public boolean crossable() {
        return true;
    }

    @Override
    public boolean walkable() {
        return true;
    }

    public String getType() {
        return type;
    }
}
