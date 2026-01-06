package main.java.dungeon_manager.back;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Map {
    private Case[][] mappy;
    //Pour aller plus vite, on garde en mémoire où sont les hero_entrance et les old_tech
    private List<int[]> hero_entrances;
    int[] old_tech;

    public Map(){
        mappy = new Case[32][32]; //Taille temporaire
        for(int i = 0; i < 32; i++){
            for(int j = 0; j < 32; j++){
                mappy[i][j] = new Case();
            }
        }
        old_tech = null;
        hero_entrances = new ArrayList<>();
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
            //if(!(mappy[old_tech[0]][old_tech[1]].getPos() instanceof OldTech )){
            // return false;
            // }

        for(int[] hero_entrance : hero_entrances){
            //if(!(mappy[old_tech[0]][old_tech[1]].getPos() instanceof HeroSpawn )){
            // return false;
            // }
        }
        return true;
    }


    public boolean has_way(int[] start, int[] end) {
        boolean[][] already_searched = new boolean[32][32];

        for(int i = 0; i < 32; i++){
            Arrays.fill(already_searched[i], false);
        }

        return dfs(start[0], start[1], end[0], end[1], already_searched);
    }

    private boolean dfs(int x, int y, int targetX, int targetY, boolean[][] visited) {
        if (x < 0 || x >= 32 || y < 0 || y >= 32) {
            return false;
        }
        if (x == targetX && y == targetY) {
            return true;
        }
        if (visited[x][y] || !mappy[x][y].isCrossable()) {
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
        for(int[] hero_entrance : hero_entrances){
            if(!has_way(hero_entrance,old_tech)){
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

    public boolean construct(int x, int y,Posable pos){
        if(mappy[x][y].construct(pos)){
            if(this.isValid()){
                return true;
            }
            mappy[x][y].setPos(null);
            return false;
        }
        return false;
    }

    public int deconstruct(int x, int y){
        return mappy[x][y].sell();
    }


}
