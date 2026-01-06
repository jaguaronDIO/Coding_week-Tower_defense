package main.java.dungeon_manager.back.unit;

import java.util.List;

public abstract class Hero extends Unit{

    protected List<int[]> movements;
    protected int damageToBase;
    protected int value;

    public Hero(String type, int[] position ) {
        super(type, position);
    }

    public int get_damage_base(){
        return damageToBase;
    }

    public List<int[]> getPositions() {
        return movements;
    }

    public void setPosition(List<int[]> movements) {
        this.movements = movements;
    }

    public int getvalue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    @Override
    public int get_damage() {
        return damage;
    }
}
