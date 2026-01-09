package dungeon_manager.back.posable;

import dungeon_manager.back.Global;
import dungeon_manager.front.Drawer;

public abstract class Posable {

    protected int value;
    protected int max_level;
    protected int level;
    protected int[] position;
    protected int dangerosity;
    protected boolean sold;
    protected boolean isAttacking;


    public int[]  getPosition() {
        return position;
    }
    public void setPosition(int[] position) {
        this.position = position;
    }

    public int getDangerosity() {
        return dangerosity;
    }

    public Posable(int max_level){
        this.max_level = Global.getmaxUpgrade(max_level);
        this.level = 1;
        this.sold = false;
    }

    public int sellValue(){
        return Math.toIntExact(Math.round(value*0.42));
    }

    public boolean isAttacking() {
        return isAttacking;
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
    public void setValue(int value){
        this.value = value;
    }


    public boolean isSold(){
        return sold;
    }

    public int sell(){
        this.sold = true;
        return this.sellValue();
    };

    public abstract void upgrade();
    public abstract void upgrade_value();


    public abstract boolean crossable();

    public abstract boolean walkable();

    public abstract void accept(Drawer drawer);

    public abstract Posable copy();
}
