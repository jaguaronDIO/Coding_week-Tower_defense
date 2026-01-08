package main.java.dungeon_manager.back;

import main.java.dungeon_manager.back.posable.Objective;
import main.java.dungeon_manager.back.posable.Posable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Mappy {
    private Case[][] mappy;
    //Pour aller plus vite, on garde en mémoire où sont les hero_entrance et les oldTechPos
    private List<int[]> heroEntrances;
    int[] oldTechPos;
    //Pour les check
    public Mappy(){
        mappy = new Case[Global.mapNblines][Global.mapNbCol]; //Taille temporaire
        for(int i = 0; i < Global.mapNblines; i++){
            for(int j = 0; j < Global.mapNbCol; j++){
                mappy[i][j] = new Case();
            }
        }
        oldTechPos = null;
        heroEntrances = new ArrayList<>();
    }

    public Case getCase(int x, int y){
        return mappy[x][y];
    }

    public void setCase(int x, int y, Posable p){
        mappy[x][y].setPos(p);
    }

    public void setConstructible(int x, int y, boolean constructible){
        mappy[x][y].setConstructible(constructible);
    }

    public boolean correctInfo(){
            if(!(mappy[oldTechPos[0]][oldTechPos[1]].getPos() instanceof Objective )){
                return false;
            } else if( !(Objects.equals(((Objective) mappy[oldTechPos[0]][oldTechPos[1]].getPos()).getType(), "OldTech")) ) {
                return false;
            }

        for(int[] hero_entrance : heroEntrances){
            if(!(mappy[hero_entrance[0]][hero_entrance[1]].getPos() instanceof Objective )){
                return false;
            } else if( !(Objects.equals(((Objective) mappy[hero_entrance[0]][hero_entrance[1]].getPos()).getType(), "Entrance")) ) {
                return false;
            }
        }
        return true;
    }


    public boolean has_way(int[] start, int[] end) {
        boolean[][] already_searched = new boolean[Global.mapNblines][Global.mapNbCol];

        for(int i = 0; i < Global.mapNblines; i++){
            Arrays.fill(already_searched[i], false);
        }

        return dfs(start[0], start[1], end[0], end[1], already_searched);
    }

    private boolean dfs(int x, int y, int targetX, int targetY, boolean[][] visited) {
        if (x < 0 || x >= Global.mapNblines || y < 0 || y >= Global.mapNbCol) {
            return false;
        }
        if (x == targetX && y == targetY) {
            return true;
        }
        if (visited[x][y] || !mappy[x][y].isWalkable()) {
            return false;
        }
        visited[x][y] = true;


        if (dfs(x + 1, y, targetX, targetY, visited)) return true;
        if (dfs(x - 1, y, targetX, targetY, visited)) return true;
        if (dfs(x, y + 1, targetX, targetY, visited)) return true;
        if (dfs(x, y - 1, targetX, targetY, visited)) return true;

        return false;

        }

    public boolean isValid(){
        for(int[] hero_entrance : heroEntrances){
            if(!has_way(hero_entrance,oldTechPos)){
                return false;
            }
        }
        return true;
    }

    public boolean isValid(boolean check_all){
        if(check_all){
            return this.correctInfo() && this.isValid();
        }
        return this.isValid();
    }

    public boolean construct(int x, int y,Posable pos, boolean inBattle){
        pos.setPosition(new int[]{y*Global.CaseWidth + Global.minLeft,x*Global.CaseHeight + Global.minTop});
        if(mappy[x][y].construct(pos,inBattle)){
            if(this.isValid()){
                return true;
            }
            mappy[x][y].setPos(null);
            return false;
        }
        return false;
    }

    public boolean construct(int x, int y,Posable pos) {
        return this.construct(x,y,pos,false);
    }


    public void setEntrance(int x, int y){
        mappy[x][y].setConstructible(false);
        Objective Entrance = new Objective("Entrance");
        Entrance.setPosition(new int[]{x, y});
        mappy[x][y].setPos(Entrance);
        heroEntrances.add(new int[]{x,y});
    }

    public void setOldTech(int x, int y){
        if(oldTechPos == null){
            oldTechPos = new int[]{x,y};
            mappy[x][y].setConstructible(false);
            Objective OldTech = new Objective("OldTech");
            OldTech.setPosition(oldTechPos);
            mappy[x][y].setPos(OldTech);
        }
    }

    public int sell(int x, int y, boolean inBattle){
        return mappy[x][y].sell(inBattle);
    }

    public int sell(int x, int y){
        return mappy[x][y].sell();
    }

    public List<int[]> getEntrances(){
        return heroEntrances;
    }

    public int[] getOldTechPos(){
        return oldTechPos;
    }

    public Objective getOldTech(){
        return (Objective) mappy[oldTechPos[0]][oldTechPos[1]].getPos();
    }
}
