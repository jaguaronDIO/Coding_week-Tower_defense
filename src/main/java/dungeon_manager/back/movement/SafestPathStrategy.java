package dungeon_manager.back.movement;

import dungeon_manager.back.Global;
import dungeon_manager.back.Mappy;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.turret.Turret;

import java.util.*;

public class SafestPathStrategy implements MovementStrategy {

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
     * Modified Dijkstra's algorithm to find shortest of the safest paths
     * First prioritizes by dangerosity, then by path length as a tiebreaker
     * Time Complexity: O(rows * cols * log(rows * cols))
     * Space Complexity: O(rows * cols)
     */
    private ArrayList<int[]> dijkstra(int startX, int startY, int targetX, int targetY, Mappy mappy) {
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

        // Priority queue: stores [x, y, dangerosity, pathLength]
        // Sorted by dangerosity first, then by path length (shortest first)
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[2] != b[2]) {
                return Integer.compare(a[2], b[2]); // Compare dangerosity
            }
            return Integer.compare(a[3], b[3]); // Compare path length as tiebreaker
        });
        pq.offer(new int[]{startX, startY, 0, 0});

        // Dangerosity array
        int[][] danger = new int[Global.mapNblines][Global.mapNbCol];
        for (int i = 0; i < Global.mapNblines; i++) {
            Arrays.fill(danger[i], Integer.MAX_VALUE);
        }
        danger[startX][startY] = 0;

        // Path length array
        int[][] pathLength = new int[Global.mapNblines][Global.mapNbCol];
        for (int i = 0; i < Global.mapNblines; i++) {
            Arrays.fill(pathLength[i], Integer.MAX_VALUE);
        }
        pathLength[startX][startY] = 0;

        // Parent map to reconstruct path
        Map<String, int[]> parent = new HashMap<>();
        parent.put(startX + "," + startY, null);

        // Directions: right, left, down, up
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        boolean found = false;

        // Dijkstra's algorithm loop
        while (!pq.isEmpty() && !found) {
            int[] current = pq.poll();
            int x = current[0];
            int y = current[1];
            int currentDanger = current[2];
            int currentLength = current[3];

            // Skip if we've already found a better path to this cell
            if (currentDanger > danger[x][y] ||
                    (currentDanger == danger[x][y] && currentLength > pathLength[x][y])) {
                continue;
            }

            // Check if we reached the target
            if (x == targetX && y == targetY) {
                found = true;
                break;
            }

            // Explore all 4 directions
            for (int[] dir : directions) {
                int newX = x + dir[0];
                int newY = y + dir[1];

                // Check boundaries
                if (newX < 0 || newX >= Global.mapNblines || newY < 0 || newY >= Global.mapNbCol) {
                    continue;
                }

                // Check if walkable
                if (!mappy.getCase(newX, newY).isWalkable()) {
                    continue;
                }

                // Calculate dangerosity of the new cell
                int cellDanger = getCaseDangerositiy(newX, newY, mappy);
                int newDanger = currentDanger + cellDanger;
                int newLength = currentLength + 1;

                // Update if this path is safer, or equally safe but shorter
                if (newDanger < danger[newX][newY] ||
                        (newDanger == danger[newX][newY] && newLength < pathLength[newX][newY])) {
                    danger[newX][newY] = newDanger;
                    pathLength[newX][newY] = newLength;
                    parent.put(newX + "," + newY, new int[]{x, y});
                    pq.offer(new int[]{newX, newY, newDanger, newLength});
                }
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

        return path;
    }

    public boolean inRange(int[] pos1, int[] pos2, int range, Mappy map, int direction) {
        switch (direction) {
            case 2:
                if ((pos1[0] <= pos2[0]) && (pos2[0] - pos1[0] <= range) && Global.getCaseFromHeroPos(pos1)[1] == Global.getCaseFromHeroPos(pos2)[1]) {
                    boolean flag = true;
                    for (int i = Global.getCaseFromHeroPos(pos1)[0]; i < Global.getCaseFromHeroPos(pos2)[0]; i++) {
                        if (map.getCase(i, Global.getCaseFromHeroPos(pos2)[1]).getPos() instanceof Wall) {
                            flag = false;
                        }
                    }
                    return flag;
                }
                return false;
            case 3:
                if ((pos1[0] >= pos2[0]) && (pos1[0] - pos2[0] <= range) && Global.getCaseFromHeroPos(pos1)[1] == Global.getCaseFromHeroPos(pos2)[1]) {
                    boolean flag = true;
                    for (int i = Global.getCaseFromHeroPos(pos1)[0]; i > Global.getCaseFromHeroPos(pos2)[0]; i--) {
                        if (map.getCase(i, Global.getCaseFromHeroPos(pos2)[1]).getPos() instanceof Wall) {
                            flag = false;
                        }
                    }
                    return flag;
                }
                return false;
            case 0:
                if ((pos1[1] <= pos2[1]) && (pos2[1] - pos1[1] <= range) && Global.getCaseFromHeroPos(pos1)[0] == Global.getCaseFromHeroPos(pos2)[0]) {
                    boolean flag = true;
                    for (int i = Global.getCaseFromHeroPos(pos1)[1]; i < Global.getCaseFromHeroPos(pos2)[1]; i++) {
                        if (map.getCase(Global.getCaseFromHeroPos(pos2)[0], i).getPos() instanceof Wall) {
                            flag = false;
                        }
                    }
                    return flag;
                }
                return false;
            case 1:
                if (((pos1[1] >= pos2[1]) && (pos1[1] - pos2[1] <= range) && Global.getCaseFromHeroPos(pos1)[0] == Global.getCaseFromHeroPos(pos2)[0])) {
                    boolean flag = true;
                    for (int i = Global.getCaseFromHeroPos(pos1)[1]; i > Global.getCaseFromHeroPos(pos2)[1]; i--) {
                        if (map.getCase(Global.getCaseFromHeroPos(pos2)[0], i).getPos() instanceof Wall) {
                            flag = false;
                        }
                    }
                    return flag;
                }
                return false;

            default:
                return this.inRange(pos1, pos2, range);
        }
    }

    public boolean inRange(int[] pos1, int[] pos2, int range) {
        return (Math.sqrt(Math.pow(pos1[0] - pos2[0], 2) + Math.pow(pos1[1] - pos2[1], 2)) < range);
    }

    public int getCaseDangerositiy(int x, int y, Mappy mappy) {
        int dangerositiy = 0;
        Posable pos = mappy.getCase(x, y).getPos();
        if (pos != null && !(pos instanceof Turret)) {
            dangerositiy += pos.getDangerosity();
        }
        for (int i = 0; i < Global.mapNblines; i++) {
            for (int j = 0; j < Global.mapNbCol; j++) {
                Posable turretPos = mappy.getCase(i, j).getPos();
                if (turretPos != null && (turretPos instanceof Turret)) {
                    if (this.inRange(Global.getCaseCenter(new int[]{x, y}), Global.getCaseCenter(turretPos.getPosition()), ((Turret) turretPos).getRange(), mappy, ((Turret) turretPos).getDirection())) {
                        dangerositiy += turretPos.getDangerosity();
                    }
                }
            }
        }
        return dangerositiy;
    }

    @Override
    public ArrayList<int[]> getPath(int x, int y, int targetX, int targetY, Mappy mappy) {
        ArrayList<int[]> path = dijkstra(x, y, targetX, targetY, mappy);

        if (path == null) {
            return null;
        }
        Collections.reverse(path);
        return path;
    }

    @Override
    public ArrayList<int[]> getMovements(int x, int y, int targetX, int targetY, Mappy mappy) {
        ArrayList<int[]> path = dijkstra(x, y, targetX, targetY, mappy);

        if (path == null) {
            return null;
        }

        return convertMovements(path);
    }
}