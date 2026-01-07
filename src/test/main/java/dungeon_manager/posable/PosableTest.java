package test.main.java.dungeon_manager.posable;

import main.java.dungeon_manager.back.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.SpikeTrap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PosableTest {

    MachineGunTurret mgt;
    Wall wall;
    SpikeTrap spikeTrap;

    @BeforeEach
    void setUp() {
        mgt = new MachineGunTurret(2);
        wall = new Wall();
        spikeTrap = new SpikeTrap(1);
    }

    @Test
    void testMachineGunTurretInitialization() {
        // Vérifie les stats par défaut de la tourelle
        assertEquals(50, mgt.getDamage(), "La tourelle devrait infliger 50 points de dégâts");
        assertEquals(12, mgt.sell(), "La vente d'une tourelle devrait rapporter 12");
        MachineGunTurret mgtB = mgt.copy();
        assertNotEquals(mgt, mgtB);
        mgt.upgrade();
        assertEquals(2, mgt.getLevel());
        assertEquals(60, mgt.getDamage());
        assertEquals(16, mgt.sell());

    }
    @Test
    void testPosableGettersAndSetters() {
        // Test basic Posable logic through MachineGunTurret
        mgt.setMaxLevel(5);
        assertEquals(5, mgt.getMaxLevel());
        mgt.setLevel(3);
        assertEquals(3, mgt.getLevel());
        assertEquals(15, mgt.getValue()); // Initial value set in constructor
    }

    @Test
    void testTurretSpecificMethods() {
        // Test methods from the Turret abstract class
        assertFalse(mgt.walkable());
        assertFalse(mgt.crossable());

        mgt.setDamage(100);
        assertEquals(100, mgt.getDamage());

        mgt.setRange(20);
        assertEquals(20, mgt.getRange());

        mgt.setAttackCooldown(30);
        assertEquals(30, mgt.getAttackCooldown());

        mgt.setActive(true);
        assertTrue(mgt.isActive());
    }

    @Test
    void testWallProperties() {
        // Le mur ne doit pas être traversable ni praticable
        assertFalse(wall.walkable(), "On ne devrait pas pouvoir marcher sur un mur");
        assertFalse(wall.crossable(), "On ne devrait pas pouvoir traverser un mur");

        // Calcul du prix de vente (90% de 15 = 13.5, arrondi à 14 par Math.round)
        assertEquals(14, wall.sell(), "La vente du mur devrait rapporter 14 (90% de 15)");
        assertEquals("Mur", wall.getName());
    }

    @Test
    void testTrapSpecificMethods() {
        // Test abstract Trap behavior via SpikeTrap
        assertTrue(spikeTrap.crossable());
        spikeTrap.setDamage(30);
        assertEquals(30, spikeTrap.getDamage());
    }

    @Test
    void testSpikeTrap() {
        assertTrue(spikeTrap.walkable(), "Le SpikeTrap doit être walkable");

        // Prix de vente (60% de 15 = 9)
        assertEquals(9, spikeTrap.sell(), "La vente du piège devrait rapporter 9 (60% de 15)");
        assertEquals("Piège à piques", spikeTrap.getName());

        SpikeTrap spikeTrapCopy = spikeTrap.copy();
        assertNotEquals(spikeTrap, spikeTrapCopy);

        // Prix d'amélioration (140% de 15 = 21)
        assertEquals(21, spikeTrap.upgrade(), "L'amélioration du piège devrait coûter 21 (140% de 15)");
    }
}