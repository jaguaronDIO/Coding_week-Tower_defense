package dungeon_manager.back.movement;

import dungeon_manager.back.Mappy;
import dungeon_manager.back.Global;

import java.util.*;

public class ShortestPathStrategy implements MovementStrategy {

    /**
     * Converts a path of coordinates into movement commands
     * @param path List of [x, y] coordinates from start to target
     * @return List of [axis, target] movement commands
     */
    private ArrayList<int[]> convertMovements(ArrayList<int[]> path) {
        if (path == null || path.size() <= 1) {
            return new ArrayList<>();
        }

        Collections.reverse(path);
        path.replaceAll(Global::getCaseCenter);

        ArrayList<int[]> res = new ArrayList<>();
        int[] prev_pos = path.get(0);

        boolean horizontal = false;
        boolean vertical = false;
        int[] current_elem = new int[2];

        for (int i = 1; i < path.size(); i++) {
            int[] pos = path.get(i);
            int[] prev = path.get(i - 1);

            if (pos[0] != prev[0]) { // horizontal
                if (!horizontal) {
                    if (current_elem[1] != 0) res.add(current_elem);
                    horizontal = true;
                    vertical = false;
                    current_elem = new int[]{0, pos[0]};
                } else {
                    current_elem[1] = pos[0];
                }
            } else if (pos[1] != prev[1]) { // vertical
                if (!vertical) {
                    if (current_elem[1] != 0) res.add(current_elem);
                    vertical = true;
                    horizontal = false;
                    current_elem = new int[]{1, pos[1]};
                } else {
                    current_elem[1] = pos[1];
                }
            }
        }


        // Add the last movement segment
        if (current_elem[1] != 0) {
            res.add(new int[]{current_elem[0], current_elem[1]});
        }

        for (int[] re : res) {
            Random rand = new Random();
            int randomNum = rand.nextInt(2 + 2 + 1) - 2;
            re[1] += randomNum;
        }

        return res;
    }

    /**
     * BFS implementation to find shortest path
     * Time Complexity: O(rows * cols)
     * Space Complexity: O(rows * cols)
     */
    private ArrayList<int[]> bfs(int startX, int startY, int targetX, int targetY, Mappy mappy) {
        // Validate boundaries
        if (startX < 0 || startX >= Global.mapNblines || startY < 0 || startY >= Global.mapNbCol ||
                targetX < 0 || targetX >= Global.mapNblines || targetY < 0 || targetY >= Global.mapNbCol) {
            return null;
        }

        // Check if start and target are walkable
        if (!mappy.getCase(startX, startY).isWalkable() ||
                !mappy.getCase(targetX, targetY).isWalkable()) {
            return null;
        }

        // If already at target
        if (startX == targetX && startY == targetY) {
            ArrayList<int[]> path = new ArrayList<>();
            path.add(new int[]{startX, startY});
            return path;
        }

        // Queue for BFS: stores [x, y] coordinates
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{startX, startY});

        // Visited array
        boolean[][] visited = new boolean[Global.mapNblines][Global.mapNbCol];
        visited[startX][startY] = true;

        // Parent map to reconstruct path
        Map<String, int[]> parent = new HashMap<>();
        parent.put(startX + "," + startY, null);

        // Directions: right, left, down, up
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        boolean found = false;

        // BFS loop
        while (!queue.isEmpty() && !found) {
            int[] current = queue.poll();
            int x = current[0];
            int y = current[1];

            // Explore all 4 directions
            for (int[] dir : directions) {
                int newX = x + dir[0];
                int newY = y + dir[1];

                // Check boundaries
                if (newX < 0 || newX >= Global.mapNblines || newY < 0 || newY >= Global.mapNbCol) {
                    continue;
                }

                // Check if already visited
                if (visited[newX][newY]) {
                    continue;
                }

                // Check if walkable
                if (!mappy.getCase(newX, newY).isWalkable()) {
                    continue;
                }

                // Mark as visited
                visited[newX][newY] = true;

                // Store parent for path reconstruction
                parent.put(newX + "," + newY, new int[]{x, y});

                // Check if we reached the target
                if (newX == targetX && newY == targetY) {
                    found = true;
                    break;
                }

                // Add to queue for further exploration
                queue.offer(new int[]{newX, newY});
            }
        }

        // If target was not found
        if (!found) {
            return null;
        }

        // Reconstruct path from target to start
        ArrayList<int[]> path = new ArrayList<>();
        String current = targetX + "," + targetY;

        while (current != null) {
            String[] coords = current.split(",");
            int x = Integer.parseInt(coords[0]);
            int y = Integer.parseInt(coords[1]);
            path.add(new int[]{x, y});

            int[] parentCoords = parent.get(current);
            if (parentCoords == null) {
                current = null;
            } else {
                current = parentCoords[0] + "," + parentCoords[1];
            }
        }

        // Path is currently from target to start, but we need start to target
        // convertMovements will reverse it, so we return as-is
        return path;
    }

    public ArrayList<int []> getPath(int x, int y, int targetX, int targetY, Mappy mappy){
        ArrayList<int[]> path = bfs(x, y, targetX, targetY, mappy);

        if (path == null) {
            return null;
        }
        Collections.reverse(path);
        return path;
    }

    @Override
    public ArrayList<int[]> getMovements(int x, int y, int targetX, int targetY, Mappy mappy) {
        ArrayList<int[]> path = bfs(x, y, targetX, targetY, mappy);

        if (path == null) {
            return null;
        }

        return convertMovements(path);
    }
}