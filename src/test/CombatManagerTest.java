package test;

import main.java.dungeon_manager.back.combat.CombatManager;
import main.java.dungeon_manager.back.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.back.posable.turret.Turret;
import main.java.dungeon_manager.back.unit.Corpo;
import main.java.dungeon_manager.back.unit.Hero;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CombatManagerTest {
    private CombatManager combat_manager;
    private ArrayList<Turret> turrets;
    private ArrayList<Hero> heroes;

    @BeforeEach
    void setUp() {
        combat_manager = new CombatManager();
        turrets = new ArrayList<>();
        heroes = new ArrayList<>();
        Turret turret1 = new MachineGunTurret(3);
        turret1.setPosition(new int[]{0,0});
        turret1.setActive(true);
        turrets.add(turret1);
        Turret turret2 = new MachineGunTurret(3);
        turret2.setPosition(new int[]{5,5});
        turret2.setActive(true);
        turrets.add(turret2);
        Hero hero1 = new Corpo("BlanpainBatard",new int[]{0,0});
        heroes.add(hero1);
        Hero hero2 = new Corpo("BlanpainBatard",new int[]{40,40}); // en petites cases
        heroes.add(hero2);
        for(Turret turret : turrets){
            combat_manager.add(turret);
        }
        for(Hero hero : heroes){
            combat_manager.add(hero);
        }
    }

    @Test
    void test_add_remove(){
        assertEquals(2,combat_manager.get_vacant_turrets().size());
        assertEquals(2,combat_manager.get_vacant_heroes().size());
        Turret turret = new MachineGunTurret(3);
        turret.setPosition(new int[]{0,0});
        combat_manager.add(turret);
        assertEquals(3,combat_manager.get_vacant_turrets().size());
        Hero hero = new Corpo("BlanpainBatard",new int[]{40,40});
        combat_manager.add(hero);
        assertEquals(3,combat_manager.get_vacant_heroes().size());
        combat_manager.remove(turret);
        assertEquals(2,combat_manager.get_vacant_turrets().size());
        combat_manager.remove(heroes.get(0));
        assertEquals(2,combat_manager.get_vacant_turrets().size());
        combat_manager.remove(heroes.get(0));
        assertEquals(2,combat_manager.get_vacant_turrets().size());
        combat_manager.remove(turret);
        assertEquals(2,combat_manager.get_vacant_turrets().size());
    }

    @Test
    void test_clean(){
        combat_manager.add((Turret) null);
        combat_manager.add((Hero) null);
        assertEquals(3,combat_manager.get_vacant_heroes().size());
        assertEquals(3,combat_manager.get_vacant_heroes().size());
        combat_manager.clean();
        assertEquals(2,combat_manager.get_vacant_heroes().size());
        assertEquals(2,combat_manager.get_vacant_heroes().size());
        heroes.getFirst().setHealth(0);
        Turret turret = turrets.getFirst() ;
        turret.sell();
        combat_manager.clean();
        assertEquals(1,combat_manager.get_vacant_turrets().size());
        assertEquals(1,combat_manager.get_vacant_heroes().size());
        assertEquals(2,turrets.size());
        assertEquals(2,heroes.size());


    }

    @Test
    void test_affect_and_liberate_force_free(){
        combat_manager.affect(turrets.getFirst(),heroes.get(1));
        assertEquals(1,combat_manager.get_vacant_turrets().size());
        assertEquals(1,combat_manager.get_vacant_heroes().size());
        combat_manager.liberate();
        assertEquals(1, combat_manager.get_vacant_turrets().size());
        assertEquals(1, combat_manager.get_vacant_heroes().size());
    }

    @Test
    void test_affect_and_liberate_free_free() {
        combat_manager.affect_all();
        assertEquals(1,combat_manager.get_vacant_turrets().size());
        assertEquals(1,combat_manager.get_vacant_heroes().size());
        combat_manager.liberate();
        assertEquals(1, combat_manager.get_vacant_turrets().size());
        assertEquals(1, combat_manager.get_vacant_heroes().size());
    }

    // faire un liberate force sur affect simple
    // faire force sur force

    @Test
    void test_affect_and_liberate_free_force() {
        combat_manager.affect_all();
        assertEquals(1,combat_manager.get_vacant_turrets().size());
        assertEquals(1,combat_manager.get_vacant_heroes().size());
        combat_manager.liberate(heroes.get(0));
        assertEquals(2, combat_manager.get_vacant_turrets().size());
        assertEquals(2, combat_manager.get_vacant_heroes().size());
    }

    @Test
    void test_affect_and_liberate_force_force() {
        combat_manager.affect(turrets.getFirst(),heroes.get(1));
        assertEquals(1,combat_manager.get_vacant_turrets().size());
        assertEquals(1,combat_manager.get_vacant_heroes().size());
        combat_manager.liberate(heroes.get(1));
        assertEquals(2, combat_manager.get_vacant_turrets().size());
        assertEquals(2, combat_manager.get_vacant_heroes().size());
    }

    @Test
    void test_affect_until_die() {
        combat_manager.affect_all();
        while (heroes.get(1).getHealth() >= 0){
            combat_manager.proceed_battle();
        }
        // la normalement il est mort
        combat_manager.liberate();
        assertEquals(2, combat_manager.get_vacant_turrets().size());
        assertEquals(1, combat_manager.get_vacant_heroes().size());
        combat_manager.clean();
        assertEquals(1, combat_manager.get_vacant_heroes().size());
        assertEquals(2, combat_manager.get_vacant_turrets().size());
    }

    // TODO
    // liberate fait 2 choses
    //faire test quand quelqu'un meurt
}