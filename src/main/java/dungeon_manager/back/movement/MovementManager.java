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
        int targetX = mappy.getOldTechPos()[0];
        int targetY = mappy.getOldTechPos()[1];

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

    public void move_monster (ArrayList<Monster> monsters){
        for (Monster monster : monsters){
            monster.getToOriginalPosition();
        }
    }

    public boolean inRange(int[] pos1, int[]pos2, int range, Mappy map, int direction){
        switch (direction) {
            case 2 :
                if((pos1[0] <= pos2[0]) && (pos1[0] - pos2[0] <= range) && Global.getCaseFromHeroPos(pos1)[1] == Global.getCaseFromHeroPos(pos2)[1]){
                    boolean flag = true;
                    for(int i = Global.getCaseFromHeroPos(pos1)[0];i<Global.getCaseFromHeroPos(pos2)[0];i++){
                        if(map.getCase(i,Global.getCaseFromHeroPos(pos2)[1]).getPos() instanceof Wall){
                            flag = false;
                        }
                    }
                    return flag;
                }
                return false;
            case 3 :
                if((pos1[0] >= pos2[0]) && (pos2[0] - pos1[0] <= range) && Global.getCaseFromHeroPos(pos1)[1] == Global.getCaseFromHeroPos(pos2)[1]){
                    boolean flag = true;
                    for(int i = Global.getCaseFromHeroPos(pos1)[0];i>Global.getCaseFromHeroPos(pos2)[0];i--){
                        if(map.getCase(i,Global.getCaseFromHeroPos(pos2)[1]).getPos() instanceof Wall){
                            flag = false;
                        }
                    }
                    return flag;
                }
                return false;
            case 0 :
                if((pos1[1] <= pos2[1]) && (pos1[1] - pos2[1] <= range) && Global.getCaseFromHeroPos(pos1)[0] == Global.getCaseFromHeroPos(pos2)[0]){
                boolean flag = true;
                for(int i = Global.getCaseFromHeroPos(pos1)[1];i<Global.getCaseFromHeroPos(pos2)[1];i++){
                    if(map.getCase(Global.getCaseFromHeroPos(pos2)[0],i).getPos() instanceof Wall){
                        flag = false;
                    }
                }
                return flag;
                }
                return false;
            case 1 :
                if(((pos1[1] >= pos2[1]) && (pos2[1] - pos1[1] <= range) && Global.getCaseFromHeroPos(pos1)[0] == Global.getCaseFromHeroPos(pos2)[0])){
                boolean flag = true;
                for(int i = Global.getCaseFromHeroPos(pos1)[1];i>Global.getCaseFromHeroPos(pos2)[1];i--){
                    if(map.getCase(Global.getCaseFromHeroPos(pos2)[1],i).getPos() instanceof Wall){
                        flag = false;
                    }
                }
                return flag;
                }
                return false;

            default :
                return this.inRange(pos1, pos2, range);
        }
    };


    public boolean inRange(int[] pos1, int[]pos2, int range){
        return (Math.sqrt(Math.pow(pos1[0] - pos2[0],2) + Math.pow(pos1[1] - pos2[1],2)) < range);
    };

    public int getCaseDangerositiy(int x, int y, Mappy mappy){
        int dangerositiy = 0;
        Posable pos = mappy.getCase(x,y).getPos();
        if(pos != null && !(pos instanceof Turret)){
            dangerositiy += pos.getDangerosity();
        }
        for(int i =0; i < Global.mapNblines; i++){
            for(int j = 0; j < Global.mapNblines;j++){
                pos = mappy.getCase(x,y).getPos();
                if(pos != null && (pos instanceof Turret)){
                    if(this.inRange(Global.getCaseCenter( new int[]{x,y}),Global.getCaseCenter(pos.getPosition()),((Turret) pos).getRange(),mappy,((Turret) pos).getDirection())) {
                        dangerositiy += pos.getDangerosity();
                    }
                }
            }
        }
        return dangerositiy;
    }
}
