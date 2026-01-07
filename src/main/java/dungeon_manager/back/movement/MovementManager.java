package main.java.dungeon_manager.back.movement;

import main.java.dungeon_manager.back.Mappy;
import main.java.dungeon_manager.back.unit.Hero;

import java.util.ArrayList;
import java.util.Collections;

public class MovementManager {

    public void setAllMovements(ArrayList<Hero> heroes, Mappy mappy){
        ArrayList<int []> res;
        for (Hero hero : heroes){
            int x = hero.getPosition()[0];
            int y = hero.getPosition()[1];
            int targetX = mappy.getOld_tech()[0];
            int targetY = mappy.getOld_tech()[1];
            res = hero.getMovementStrategy().compute(x, y, targetX, targetY, mappy);
            if (res != null) {
                hero.setMovements(res);
            }
        }
    }

    public void move (ArrayList<Hero> heroes){
        for (Hero hero : heroes){
            hero.move();
        }
    }
}
