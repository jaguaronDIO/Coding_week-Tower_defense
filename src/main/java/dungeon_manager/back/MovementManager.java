package main.java.dungeon_manager.back;

import main.java.dungeon_manager.back.unit.Hero;

import java.util.ArrayList;
import java.util.Collections;

public class MovementManager {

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
                        res.add(current_elem);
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
                        res.add(current_elem);
                    }
                    horizontal = false;
                    vertical = true;
                    current_elem[0] = 1;
                    current_elem[1] = diffy / Math.abs(diffy);
                }
            }
        }

        return res;
    }

    public void setAllMovements(ArrayList<Hero> heroes, Mappy mappy){
        ArrayList<int []> res;
        for (Hero hero : heroes){
            int x = hero.getPosition()[0];
            int y = hero.getPosition()[1];
            int targetX = mappy.getOld_tech()[0];
            int targetY = mappy.getOld_tech()[1];
            boolean[][] visited = new boolean[][]{};
            res = dfs(x, y, targetX, targetY, visited, mappy);
            if (res != null) {
                res = convertMovements(res);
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
