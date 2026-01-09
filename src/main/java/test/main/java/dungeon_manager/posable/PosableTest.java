package test.main.java.dungeon_manager.posable;

import dungeon_manager.back.posable.turret.MachineGunTurret;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.trap.SpikeTrap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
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
    @DisplayName("test machinegun")
    void testMachineGunTurret() {
        // Vérifie les stats par défaut de la tourelle
        assertEquals(50, mgt.getDamage(), "damage should be 50");
        assertEquals(12, mgt.sell(), "sell price should be 12");
        MachineGunTurret mgtB = mgt.copy();
        assertNotEquals(mgt, mgtB);
        mgt.upgrade();
        assertEquals(2, mgt.getLevel(), "level should have been upgraded by 1");
        assertEquals(60, mgt.getDamage(), "damage should have been multiplied by 1.2");
        assertEquals(16, mgt.sell(), "sell price should have been multiplied by 1.4");

    }
    @Test
    @DisplayName("Test functions for all posable objects")
    void testPosableGettersAndSetters() {
        // Test basic Posable logic through MachineGunTurret
        mgt.setMaxLevel(5);
        assertEquals(5, mgt.getMaxLevel(), "Max level should be 5");
        mgt.setLevel(3);
        assertEquals(3, mgt.getLevel(), "Level should be 3");
        assertEquals(15, mgt.getValue(), "value should be 15"); // Initial value set in constructor
    }

    @Test
    @DisplayName("Test functions for all turret objects")
    void testTurretSpecificMethods() {
        // Test methods from the Turret abstract class
        assertFalse(mgt.walkable(), "turrets should not be walkable");
        assertFalse(mgt.crossable(), "turrets should not be crossable");

        mgt.setDamage(100);
        assertEquals(100, mgt.getDamage(), "damage should be 100");

        mgt.setRange(20);
        assertEquals(20, mgt.getRange(), "range should be 20");

        mgt.setAttackCooldown(30);
        assertEquals(30, mgt.getAttackCooldown(), "attack cooldown should be 30");

        mgt.setActive(true);
        assertTrue(mgt.isActive(), "turret should be active");
    }

    @Test
    @DisplayName("Test wall functions")
    void testWallProperties() {
        // Le mur ne doit pas être traversable ni praticable
        assertFalse(wall.walkable(), "walls should not be walkable");
        assertFalse(wall.crossable(), "walls should not be crossable");

        // Calcul du prix de vente (90% de 15 = 13.5, arrondi à 14 par Math.round)
        assertEquals(14, wall.sell(), "sell value should be 14 (90% of 15)");
        assertEquals("Mur", wall.getName(), "wall name should be 'Mur'");
    }

    @Test
    @DisplayName("Test des méthodes commune aux pièges")
    void testTrapSpecificMethods() {
        // Test abstract Trap behavior via SpikeTrap
        assertTrue(spikeTrap.crossable(), "SpikeTrap should be crossable");
        spikeTrap.setDamage(30);
        assertEquals(30, spikeTrap.getDamage(), "damage should be 30");
    }

    @Test

    void testSpikeTrap() {
        assertTrue(spikeTrap.walkable(), "Le SpikeTrap doit être walkable");

        // Prix de vente (60% de 15 = 9)
        assertEquals(9, spikeTrap.sell(), "La vente du piège devrait rapporter 9 (60% de 15)");
        assertEquals("Piège à piques", spikeTrap.getName(), "Spike traps name should be 'Pièges à piques'");

        SpikeTrap spikeTrapCopy = spikeTrap.copy();
        assertNotEquals(spikeTrap, spikeTrapCopy, "copy should be new instance");

        // Prix d'amélioration (140% de 15 = 21)
        spikeTrap.upgrade();
        assertEquals(21, spikeTrap.getValue(), "upgrade should cost 21 (140% de 15)");
    }
}