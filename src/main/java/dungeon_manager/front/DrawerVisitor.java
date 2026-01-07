package main.java.dungeon_manager.front;

import main.java.dungeon_manager.back.posable.Objective;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.SpikeTrap;
import main.java.dungeon_manager.back.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.back.unit.Corpo;

public interface DrawerVisitor {
    void drawEmpty(int i, int j);
    void drawUser(int i, int j) throws Exception;
    void drawMoney(int money, int x, int y, boolean accepted);
    void drawCorpo(Corpo corpo, int i, int j);
    void drawWall(Wall wall, int i, int j);
    void drawSpikeTrap(SpikeTrap spikeTrap, int i, int j);
    void drawMachineGunTurret(MachineGunTurret machineGunTurret, int i, int j);
    void drawObjective(Objective objective, int i, int j);
    // void drawGame(Game game);
}
