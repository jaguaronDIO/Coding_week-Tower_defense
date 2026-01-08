package main.java.dungeon_manager.back.posable.spawner;

import main.java.dungeon_manager.back.Global;
import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.unit.Hero.Hero;
import main.java.dungeon_manager.back.unit.Monster.Monster;

import java.util.Random;

public abstract class Spawner extends Posable {
    protected Monster monster;
    protected int maxMonster;
    protected int currentMonster;
    protected int spawnCooldown;
    protected int currentSpawnCooldown;
    protected Random random;


    public Spawner(int max_level) {
        super(max_level);
        random = new Random();

    }

    @Override
    public boolean crossable() {
        return true;
    }

    @Override
    public boolean walkable() {
        return true;
    }

    public abstract int sell();

    public void getMaxMonster(){
        this.maxMonster = this.maxMonster;
    }
    public void setMaxMonster(int max){
        this.maxMonster = max;
    }

    public void setMonster(Monster monster){
        this.monster = monster;
    }

    public int getCurrentMonster(){
        return this.currentMonster;
    }

    public void setCurrentMonster(int current){
        this.currentMonster = current;
    }

    public int getSpawnCooldown(){
        return this.spawnCooldown;
    }
    public void setSpawnCooldown(int spawnCooldown){
        this.spawnCooldown = spawnCooldown;
    }
    public int getCurrentSpawnCooldown(){
        return this.currentSpawnCooldown;
    }

    public void resetCurrentSpawnCooldown(){
        this.currentSpawnCooldown = this.spawnCooldown;
    }

    public void decreaseCurrentSpawnCooldown(){
        this.currentSpawnCooldown--;
    }

    public void decreaseCurrentMonster(){
        this.currentMonster--;
    }

    public void increaseCurrentMonster(){
        this.currentMonster++;
    }

    public Monster spawn(){
        if(this.currentMonster < this.maxMonster){
            if(this.currentSpawnCooldown <= 0){
                Monster monster = this.monster.copy();
                int[] case_pos = Global.getCaseUpLeft(this.position);
                int[] new_pos = new int[]{case_pos[0] + random.nextInt(Global.CaseHeight-1), case_pos[1]+random.nextInt(Global.CaseWidth-1)};
                monster.setPosition(new_pos);
                this.resetCurrentSpawnCooldown();
                this.increaseCurrentMonster();
                return monster;
            } else {
                this.decreaseCurrentSpawnCooldown();
                return null;
            }
        }
        return null;
    }

    @Override
    public abstract Spawner copy();

}
