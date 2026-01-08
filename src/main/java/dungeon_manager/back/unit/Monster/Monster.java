package main.java.dungeon_manager.back.unit.Monster;

import main.java.dungeon_manager.back.movement.MovementStrategy;

import main.java.dungeon_manager.back.unit.Unit;
import main.java.dungeon_manager.front.Drawer;

import java.util.ArrayList;

public abstract class Monster extends Unit {
    protected int[] originalPosition;

    public Monster(String type, int[] position ) {
        super(type, position);
        this.originalPosition = position;
    }

    public void hasToDie(){
        this.setHealth(0);
    };

    @Override
    public int get_damage() {
        return damage;
    }

    public void getToOriginalPosition(){
        if(!inCombat){
            if(this.currentCooldown == 0){
                if(this.position[0] < this.originalPosition[0]){
                    this.position[0]++;
                } else if(this.position[0] > this.originalPosition[0]){
                    this.position[0]--;
                }
                if(this.position[1] < this.originalPosition[1]){
                    this.position[1]++;
                } else if(this.position[1] > this.originalPosition[1]){
                    this.position[1]--;
                }
                this.resetCooldown();
            } else {
                this.decreaseCooldown();
            }

        }

        }


    @Override
    public abstract Monster copy() ;

    public abstract void accept(Drawer drawer);
}
