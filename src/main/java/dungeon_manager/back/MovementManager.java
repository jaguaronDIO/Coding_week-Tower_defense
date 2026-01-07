package main.java.dungeon_manager.back;

import main.java.dungeon_manager.back.unit.Hero;

import java.util.ArrayList;

public class MovementManager {

    private ArrayList<int []> dfs(int x, int y, int targetX, int targetY, boolean[][] visited, Map mappy) {
        if (x < 0 || x >= 10 || y < 0 || y >= 22) {
            return null;
        }
        if (x == targetX && y == targetY) {
            ArrayList<int[]> sol = new ArrayList<>();
            sol.add(new int[]{x, y});
            return sol;
        }
        if (visited[x][y] || !mappy.getCase(x, y).isWalkable()) {
            return null;
        }
        visited[x][y] = true;

        int max_len = 1000000000;
        ArrayList<int[]>  best_path = new ArrayList<>();
        ArrayList<int[]>  current_path;

        current_path = dfs(x + 1, y, targetX, targetY, visited, mappy);
        if (current_path != null){
            current_path.add(new int[]{x, y});
            if (current_path.size() < max_len ){
                max_len = current_path.size();
                best_path = current_path;
            }
        }
        current_path = dfs(x - 1, y, targetX, targetY, visited, mappy);
        if (current_path != null){
            current_path.add(new int[]{x, y});
            if (current_path.size() < max_len ){
                max_len = current_path.size();
                best_path = current_path;
            }
        }
        current_path = dfs(x , y+1, targetX, targetY, visited, mappy);
        if (current_path != null){
            current_path.add(new int[]{x, y});
            if (current_path.size() < max_len ){
                max_len = current_path.size();
                best_path = current_path;
            }
        }
        current_path = dfs(x, y-1, targetX, targetY, visited, mappy);
        if (current_path != null){
            current_path.add(new int[]{x, y});
            if (current_path.size() < max_len ){
                best_path = current_path;
            }
        }

        return best_path;

    }

    public void init(ArrayList<Hero> heroes, Map mappy){
        for (Hero hero : heroes){

        }
    }

    public void move (ArrayList<Hero> heroes){

    }
}
