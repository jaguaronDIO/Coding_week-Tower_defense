package dungeon_manager.back.movement;

import dungeon_manager.back.Global;
import dungeon_manager.back.Mappy;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.turret.Turret;
import dungeon_manager.back.unit.Hero.Hero;
import dungeon_manager.back.unit.Monster.Monster;

import javax.swing.text.Position;
import java.util.ArrayList;
import java.util.List;

public class MovementManager {

    public List<ArrayList<int[]>> getPaths(ArrayList<Hero> heroes, Mappy mappy){
        List<ArrayList<int[]>> res = new ArrayList<>();
        for (Hero hero : heroes){
            int[] heroPos = Global.getCaseFromHeroPos(hero.getPosition());
            int x = heroPos[0];
            int y = heroPos[1];
            int targetX = mappy.getOldTechPos()[0];
            int targetY = mappy.getOldTechPos()[1];
            res.add(hero.getMovementStrategy().getPath(x, y, targetX, targetY, mappy));
        }
        return res;
    }

    public void setAllMovements(ArrayList<Hero> heroes, Mappy mappy){
        for (Hero hero : heroes){
            int[] heroPos = Global.getCaseFromHeroPos(hero.getPosition());
            int x = heroPos[0];
            int y = heroPos[1];
            int targetX = mappy.getOldTechPos()[0];
            int targetY = mappy.getOldTechPos()[1];

            ArrayList<int[]> res = hero.getMovementStrategy().getMovements(x, y, targetX, targetY, mappy);

            if (res != null && !res.isEmpty()) {
                hero.setMovements(res);
                int tot = 0;
                int[] prev_pos = new int[]{x, y};
                for (int[]re : res){
                    tot += Math.abs(prev_pos[re[0]] - re[1]);
                    prev_pos[re[0]] += re[1];
                }
                hero.setDist(tot);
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
        int targetX = mappy.getOldTechPos()[0];
        int targetY = mappy.getOldTechPos()[1];

        ArrayList<int[]> res = hero.getMovementStrategy().getMovements(x, y, targetX, targetY, mappy);

        if (res != null && !res.isEmpty()) {
            hero.setMovements(res);
            int tot = 0;
            int[] prev_pos = new int[]{x, y};
            for (int[]re : res){
                tot += Math.abs(prev_pos[re[0]] - re[1]);
                prev_pos[re[0]] += re[1];
            }
            hero.setDist(tot);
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

    public void move_monster (ArrayList<Monster> monsters){
        for (Monster monster : monsters){
            monster.getToOriginalPosition();
        }
    }




}
