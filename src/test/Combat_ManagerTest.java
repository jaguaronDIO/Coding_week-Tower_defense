package test;

import main.java.dungeon_manager.back.combat.Combat_Manager;
import main.java.dungeon_manager.back.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.back.posable.turret.Turret;
import main.java.dungeon_manager.back.unit.Corpo;
import main.java.dungeon_manager.back.unit.Hero;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class Combat_ManagerTest {
    private Combat_Manager combat_manager;
    private ArrayList<Turret> turrets;
    private ArrayList<Hero> heroes;

    @BeforeEach
    void setUp() {
        combat_manager = new Combat_Manager();
        turrets = new ArrayList<>();
        heroes = new ArrayList<>();
        Turret turret1 = new MachineGunTurret();
        turret1.setPosition(new int[]{0,0});
        turrets.add(turret1);
        Turret turret2 = new MachineGunTurret();
        turret2.setPosition(new int[]{5,5});
        turrets.add(turret2);
        Hero hero1 = new Corpo("BlanpainBatard",new int[]{0,0});
        heroes.add(hero1);
        Hero hero2 = new Corpo("BlanpainBatard",new int[]{40,40});
        heroes.add(hero2);
        for(Turret turret : turrets){
            combat_manager.add_Posable(turret);
        }
        for(Hero hero : heroes){
            combat_manager.add_hero(hero);
        }

        
    }

}