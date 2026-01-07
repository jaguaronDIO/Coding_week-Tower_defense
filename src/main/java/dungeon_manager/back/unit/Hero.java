package main.java.dungeon_manager.back.unit;

import main.java.dungeon_manager.front.Drawer;

import java.util.ArrayList;

public abstract class Hero extends Unit{

    protected ArrayList<int[]> movements;
    protected int damageToBase;
    protected int value;
    protected int[] currentMovement;
    protected int dist;

    public Hero(String type, int[] position ) {
        super(type, position);
    }

    public int get_damage_base(){
        return damageToBase;
    }

    public ArrayList<int[]> getMovements() {
        return movements;
    }

    public void setMovements(ArrayList<int[]> movements) {
        this.movements = movements;
        this.currentMovement = movements.get(0);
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

    public void move(){

        if (!inCombat) {
            if (position[currentMovement[0]] < currentMovement[1]){
                position[currentMovement[0]]++;
            }else if (position[currentMovement[0]] > currentMovement[1]){
                position[currentMovement[0]]--;
            }
        }

        if (position[currentMovement[0]] == currentMovement[1]) {
            movements.remove(0);
            if (!movements.isEmpty()) {
                currentMovement = movements.get(0);
            }
        }

    }

    public int getDist() {
        return dist;
    }

    public abstract void accept(Drawer drawer);
}
