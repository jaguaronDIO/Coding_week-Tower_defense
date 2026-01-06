package main.java.dungeon_manager.back.posable;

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
    public int upgrade() {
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

    @Override
    public Posable copy() {
        return new Objective(getType());
    }
}
