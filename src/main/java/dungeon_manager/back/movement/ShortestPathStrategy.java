package main.java.dungeon_manager.back.movement;

import main.java.dungeon_manager.back.Mappy;
import main.java.dungeon_manager.back.unit.Hero;

import java.util.ArrayList;
import java.util.Collections;

public class ShortestPathStrategy implements MovementStrategy{

    private ArrayList<int []> convertMovements(ArrayList<int []> mov){
        Collections.reverse(mov);
        ArrayList<int []> res = new ArrayList<>();
        int [] prev_pos = mov.get(0);
        mov.remove(0);
        boolean horizontal = false;
        boolean vertical = false;
        int[] current_elem = new int[2];
        int diffx, diffy;
        for (int [] pos : mov){
            diffx = pos[0] - prev_pos[0];
            diffy = pos[1] - prev_pos[1];
            if (diffx != 0){
                if (horizontal) {
                    current_elem[1] += diffx / Math.abs(diffx);
                } else {
                    if (current_elem[1] != 0){
                        res.add(new int[]{current_elem[0], current_elem[1]});;
                    }
                    vertical = false;
                    horizontal = true;
                    current_elem[0] = 0;
                    current_elem[1] = diffx / Math.abs(diffx);
                }
            } else {
                if (vertical) {
                    current_elem[1] += diffy / Math.abs(diffy);
                } else {
                    if (current_elem[1] != 0){
                        res.add(new int[]{current_elem[0], current_elem[1]});;
                    }
                    horizontal = false;
                    vertical = true;
                    current_elem[0] = 1;
                    current_elem[1] = diffy / Math.abs(diffy);
                }
            }
        }

        if (current_elem[1] != 0) {
            res.add(new int[]{current_elem[0], current_elem[1]});
        }

        return res;
    }

    private ArrayList<int []> dfs(int x, int y, int targetX, int targetY, boolean[][] visited, Mappy mappy) {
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
        if (current_path != null) {
            current_path.add(new int[]{x, y});
            if (current_path.size() < max_len) {
                best_path = current_path;
            }
        }
        return best_path;

    }

    public ArrayList<int []> compute(int x, int y, int targetX, int targetY, Mappy mappy){
        return convertMovements(dfs(x,y, targetX, targetY, new boolean[10][22], mappy));
    }
}
