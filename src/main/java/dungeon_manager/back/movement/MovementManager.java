package main.java.dungeon_manager.back.movement;

import main.java.dungeon_manager.back.Global;
import main.java.dungeon_manager.back.Mappy;
import main.java.dungeon_manager.back.unit.Hero;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MovementManager {

    public List<ArrayList<int[]>> getPaths(ArrayList<Hero> heroes, Mappy mappy){
        List<ArrayList<int[]>> res = new ArrayList<>();
        for (Hero hero : heroes){
            int[] heroPos = Global.getCaseFromHeroPos(hero.getPosition());
            int x = heroPos[0];
            int y = heroPos[1];
            int targetX = mappy.getOld_tech()[0];
            int targetY = mappy.getOld_tech()[1];
            res.add(hero.getMovementStrategy().getPath(x, y, targetX, targetY, mappy));
        }
        return res;
    }

    public void setAllMovements(ArrayList<Hero> heroes, Mappy mappy){
        for (Hero hero : heroes){
            int[] heroPos = Global.getCaseFromHeroPos(hero.getPosition());
            int x = heroPos[0];
            int y = heroPos[1];
            int targetX = mappy.getOld_tech()[0];
            int targetY = mappy.getOld_tech()[1];

            ArrayList<int[]> res = hero.getMovementStrategy().getMovements(x, y, targetX, targetY, mappy);
            ArrayList<int[]> path = hero.getMovementStrategy().getPath(x, y, targetX, targetY, mappy);

            if (res != null && !res.isEmpty() && path != null) {
                hero.setMovements(res);
                hero.setDist(path.size()*Global.CaseHeight);
            } else {
                // No valid movements
                hero.setMovements(new ArrayList<>()); // empty list
                hero.setDist(0);
            }
        }
    }

    public void setMovements(Hero hero, Mappy mappy) {
        int[] heroPos = Global.getCaseFromHeroPos(hero.getPosition());
        int x = heroPos[0];
        int y = heroPos[1];
        int targetX = mappy.getOld_tech()[0];
        int targetY = mappy.getOld_tech()[1];

        ArrayList<int[]> res = hero.getMovementStrategy().getMovements(x, y, targetX, targetY, mappy);
        ArrayList<int[]> path = hero.getMovementStrategy().getPath(x, y, targetX, targetY, mappy);

        if (res != null && !res.isEmpty() && path != null) {
            hero.setMovements(res);
            hero.setDist(path.size()*Global.CaseHeight);
        } else {
            // No valid movements
            hero.setMovements(new ArrayList<>()); // empty list
            hero.setDist(0);
        }
    }


    public void move (ArrayList<Hero> heroes){
        for (Hero hero : heroes){
            hero.move();
            hero.setDist(hero.getDist()-1);
        }
    }
}
