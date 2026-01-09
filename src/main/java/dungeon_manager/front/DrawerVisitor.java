package dungeon_manager.front;

import dungeon_manager.back.posable.Objective;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.spawner.Spawner;
import dungeon_manager.back.posable.trap.Caltrop;
import dungeon_manager.back.posable.trap.Landmine;
import dungeon_manager.back.posable.trap.SpikeTrap;
import dungeon_manager.back.posable.turret.*;
import dungeon_manager.back.unit.Hero.Corpo;
import dungeon_manager.back.unit.Hero.Merc;
import dungeon_manager.back.unit.Hero.Stan;
import dungeon_manager.back.unit.Monster.Sbire;
import dungeon_manager.back.unit.Monster.Stagiaires;

public interface DrawerVisitor {
    void drawEmpty(int i, int j);
    void drawCase(int i, int j) throws Exception;

    void drawUser(int i, int j) throws Exception;
    void drawUserMoney(int value);
    void drawCosts(int money, int x, int y, boolean accepted);
    void drawCategoryTitle(String title, int x, int y);
    void drawShop();
    void drawUpgrade(int value);

    void drawCorpo(Corpo corpo, int i, int j);
    void drawMerc(Merc merc, int i, int j);
    void drawStan(Stan stan, int i, int j);

    void drawSbire(Sbire sbire, int i, int j);
    void drawStagiaires(Stagiaires stagiaire, int i, int j);

    void drawWall(Wall wall, int i, int j);

    void drawSpikeTrap(SpikeTrap spikeTrap, int i, int j);
    void drawCaltrop(Caltrop caltrop, int i, int j);
    void drawLandmine(Landmine landmine, int i, int j);


    void drawSpawner(Spawner spawner, int i, int j);

    void drawMachineGunTurret(MachineGunTurret machineGunTurret, int i, int j);
    void drawRocketTurret(RocketTurret rocketTurret, int i, int j);

    void drawUpBaseTurret(UpBaseTurret turret, int i, int j);
    void drawDownBaseTurret(DownBaseTurret turret, int i, int j);
    void drawLeftBaseTurret(LeftBaseTurret turret, int i, int j);
    void drawRightBaseTurret(RightBaseTurret turret, int i, int j);

    void drawObjective(Objective objective, int i, int j);
    void drawHealth(int currentHealth, int maxHealth);
    void drawMode(Boolean inBattle);
    void drawMessageEnd(boolean win);
    void drawControls();
}
