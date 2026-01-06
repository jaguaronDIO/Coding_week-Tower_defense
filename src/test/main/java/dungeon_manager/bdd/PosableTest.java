package test.main.java.dungeon_manager.bdd;

import main.java.dungeon_manager.bdd.game.Corpo;
import main.java.dungeon_manager.bdd.game.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.bdd.game.posable.Wall;
import main.java.dungeon_manager.bdd.game.posable.trap.SpikeTrap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PosableTest {

    MachineGunTurret mgt;
    Wall wall;
    SpikeTrap spikeTrap;
    Corpo yohvann;

    @BeforeEach
    void setUp() {
        mgt = new MachineGunTurret();
        wall = new Wall();
        spikeTrap = new SpikeTrap();
        yohvann = new Corpo("enemy", new int[]{0,0});
    }

    @Test
    void testMachineGunTurretInitialization() {
        // Vérifie les stats par défaut de la tourelle
        assertEquals(50, mgt.getDamage(), "La tourelle devrait infliger 5 points de dégâts");
        assertEquals(12, mgt.sell(), "La vente d'une tourelle devrait rapporter 0 par défaut");
    }

    @Test
    void testWallProperties() {
        // Le mur ne doit pas être traversable ni praticable
        assertFalse(wall.walkable(), "On ne devrait pas pouvoir marcher sur un mur");
        assertFalse(wall.crossable(), "On ne devrait pas pouvoir traverser un mur");

        // Calcul du prix de vente (90% de 15 = 13.5, arrondi à 14 par Math.round)
        assertEquals(14, wall.sell(), "La vente du mur devrait rapporter 14 (90% de 15)");
    }

    @Test
    void testSpikeTrap() {
        assertTrue(spikeTrap.walkable(), "Le SpikeTrap doit être walkable");

        // Prix de vente (60% de 15 = 9)
        assertEquals(9, spikeTrap.sell(), "La vente du piège devrait rapporter 9 (60% de 15)");

        // Prix d'amélioration (140% de 15 = 21)
        assertEquals(21, spikeTrap.level_up(), "L'amélioration du piège devrait coûter 21 (140% de 15)");
    }
}