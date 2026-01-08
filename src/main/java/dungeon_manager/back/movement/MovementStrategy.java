package dungeon_manager.back.movement;

import dungeon_manager.back.Mappy;
import dungeon_manager.back.unit.Hero.Hero;

import java.util.ArrayList;

public interface MovementStrategy {
    ArrayList<int []> getMovements(int x, int y, int targetX, int targetY, Mappy mappy);
    ArrayList<int []> getPath(int x, int y, int targetX, int targetY, Mappy mappy);
}
