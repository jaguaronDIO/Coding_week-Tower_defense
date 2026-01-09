package main.java.dungeon_manager.unit;

import dungeon_manager.back.unit.Hero.Corpo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

@DisplayName("Corpo Unit Tests")
class CorpoTest {

    private Corpo corpo;
    private int[] initialPosition;

    @BeforeEach
    void setUp() {
        initialPosition = new int[]{5, 10};
        corpo = new Corpo("Corpo", initialPosition);
    }

    @Test
    @DisplayName("Should initialize Corpo with correct type")
    void testCorpoType() {
        assertEquals("Corpo", corpo.getType());
    }

    @Test
    @DisplayName("Should initialize Corpo with correct position")
    void testCorpoPosition() {
        assertArrayEquals(new int[]{5, 10}, corpo.getPosition());
    }

    @Test
    @DisplayName("Should initialize damage to 110")
    void testCorpoDamage() {
        assertEquals(110, corpo.get_damage());
    }

    @Test
    @DisplayName("Should initialize health to 2000")
    void testCorpoHealth() {
        assertEquals(2000, corpo.getHealth());
    }

    @Test
    @DisplayName("Should initialize damageToBase to 1")
    void testCorpoDamageToBase() {
        assertEquals(1, corpo.get_damage_base());
    }

    @Test
    @DisplayName("Should initialize depCooldown to 20")
    void testCorpoDepCooldown() {
        assertEquals(20, corpo.getDepCooldown());
    }

    @Test
    @DisplayName("Should initialize value to 400")
    void testCorpoValue() {
        assertEquals(400, corpo.getvalue());
    }

    @Test
    @DisplayName("Should initialize range to 5")
    void testCorpoRange() {
        assertEquals(5, corpo.getRange());
    }

    @Test
    @DisplayName("Should set and get health correctly")
    void testSetHealth() {
        corpo.setHealth(50);
        assertEquals(50, corpo.getHealth());
    }

    @Test
    @DisplayName("Should set and get damage correctly")
    void testSetDamage() {
        corpo.setDamage(30);
        assertEquals(30, corpo.get_damage());
    }

    @Test
    @DisplayName("Should set and get range correctly")
    void testSetRange() {
        corpo.setRange(15);
        assertEquals(15, corpo.getRange());
    }

    @Test
    @DisplayName("Should set and get depCooldown correctly")
    void testSetDepCooldown() {
        corpo.setDepCooldown(5);
        assertEquals(5, corpo.getDepCooldown());
    }

    @Test
    @DisplayName("Should set and get value correctly")
    void testSetValue() {
        corpo.setValue(10);
        assertEquals(10, corpo.getvalue());
    }

    @Test
    @DisplayName("Should set and get combat status correctly")
    void testInCombat() {
        assertFalse(corpo.isInCombat());
        corpo.setInCombat(true);
        assertTrue(corpo.isInCombat());
    }

    @Test
    @DisplayName("Should move up (direction 0) correctly")
    void testMoveUp() {
        while(corpo.getCurrentCooldown() != 0) {
            corpo.move(0);
        }
        corpo.move(0);
        assertArrayEquals(new int[]{4, 10}, corpo.getPosition());
        assertEquals(corpo.getDepCooldown(), corpo.getCurrentCooldown());

    }

    @Test
    @DisplayName("Should move down (direction 1) correctly")
    void testMoveDown() {
        while(corpo.getCurrentCooldown() != 0) {
            corpo.move(1);
        }
        corpo.move(1);
        assertArrayEquals(new int[]{6, 10}, corpo.getPosition());
        assertEquals(corpo.getDepCooldown(), corpo.getCurrentCooldown());

    }

    @Test
    @DisplayName("Should move left (direction 2) correctly")
    void testMoveLeft() {
        while(corpo.getCurrentCooldown() != 0) {
            corpo.move(2);
        }
        corpo.move(2);
        assertArrayEquals(new int[]{5, 9}, corpo.getPosition());
        assertEquals(corpo.getDepCooldown(), corpo.getCurrentCooldown());
    }

    @Test
    @DisplayName("Should move right (direction 3) correctly")
    void testMoveRight() {
        while(corpo.getCurrentCooldown() != 0){
            corpo.move(3);
        }
        corpo.move(3);
        assertArrayEquals(new int[]{5, 11}, corpo.getPosition());
        assertEquals(corpo.getDepCooldown(), corpo.getCurrentCooldown());
    }

    @Test
    @DisplayName("Should handle multiple moves correctly")
    void testMultipleMoves() {
        while(corpo.getCurrentCooldown() != 0) {
            corpo.move(0);
        }
        corpo.move(0); // up
        while(corpo.getCurrentCooldown() != 0) {
            corpo.move(3);
        }
        corpo.move(3); // right
        assertArrayEquals(new int[]{4, 11}, corpo.getPosition());
    }

    @Test
    @DisplayName("Should set and get movement positions")
    void testSetAndGetPositions() {
        ArrayList<int[]> movements;
        movements = new ArrayList<int[]>();
        movements.add(new int[]{0, 3});
        movements.add(new int[]{1, 7});
        movements.add(new int[]{0, 5});
        movements.add(new int[]{1, 10});

        corpo.setMovements(movements);
        assertEquals(movements, corpo.getMovements());

        // Move to (4, 10)
        while(corpo.getCurrentCooldown() != 0) corpo.move();
        corpo.move();
        assertEquals(4, corpo.getPosition()[0]);

        // Move to (3, 10)
        while(corpo.getCurrentCooldown() != 0) corpo.move();
        corpo.move();
        assertEquals(3, corpo.getPosition()[0]);

        // Move to (3, 9)
        while(corpo.getCurrentCooldown() != 0) corpo.move();
        corpo.move();
        assertEquals(9, corpo.getPosition()[1]);

        // Move to (3, 8)
        while(corpo.getCurrentCooldown() != 0) corpo.move();
        corpo.move();
        assertEquals(8, corpo.getPosition()[1]);

        // Move to (3, 7)
        while(corpo.getCurrentCooldown() != 0) corpo.move();
        corpo.move();
        assertEquals(7, corpo.getPosition()[1]);

        // Move to (4, 7)
        while(corpo.getCurrentCooldown() != 0) corpo.move();
        corpo.move();
        assertEquals(4, corpo.getPosition()[0]);

        // Move to (5, 7)
        while(corpo.getCurrentCooldown() != 0) corpo.move();
        corpo.move();
        assertEquals(5, corpo.getPosition()[0]);

        // Move to (5, 8)
        while(corpo.getCurrentCooldown() != 0) corpo.move();
        corpo.move();
        assertEquals(8, corpo.getPosition()[1]);

        // Move to (5, 9)
        while(corpo.getCurrentCooldown() != 0) corpo.move();
        corpo.move();
        assertEquals(9, corpo.getPosition()[1]);

        // Move to (5, 10)
        while(corpo.getCurrentCooldown() != 0) corpo.move();
        corpo.move();
        assertEquals(10, corpo.getPosition()[1]);
    }


    @Test
    @DisplayName("Should create multiple Corpo instances independently")
    void testMultipleInstances() {
        Corpo corpo1 = new Corpo("Corpo1", new int[]{0, 0});
        Corpo corpo2 = new Corpo("Corpo2", new int[]{10, 10});

        corpo1.setHealth(50);
        corpo2.setHealth(75);

        assertEquals(50, corpo1.getHealth());
        assertEquals(75, corpo2.getHealth());
        assertArrayEquals(new int[]{0, 0}, corpo1.getPosition());
        assertArrayEquals(new int[]{10, 10}, corpo2.getPosition());
    }

    @Test
    @DisplayName("Should simulate combat scenario")
    void testCombatScenario() {
        corpo.setInCombat(true);
        assertTrue(corpo.isInCombat());

        int initialHealth = corpo.getHealth();
        corpo.setHealth(initialHealth - corpo.get_damage());

        assertEquals(1890, corpo.getHealth());
    }

    @Test
    @DisplayName("Should handle zero health")
    void testZeroHealth() {
        corpo.setHealth(0);
        assertEquals(0, corpo.getHealth());
    }

    @Test
    @DisplayName("Should handle negative position values")
    void testNegativePosition() {
        Corpo corpoNegative = new Corpo("CorpoNeg", new int[]{-5, -10});
        assertArrayEquals(new int[]{-5, -10}, corpoNegative.getPosition());
    }

    @Test
    @DisplayName("Should deep copy the corpo")
    void testCopy(){
        Corpo Yohvann = new Corpo("groundUnit", new int[]{5, 10});
        Corpo Yovhann = (Corpo) Yohvann.copy();
        assertEquals(Yovhann.getHealth(), Yohvann.getHealth());
        Yohvann.setHealth(1);
        assertNotEquals(Yovhann.getHealth(), Yohvann.getHealth());
    }
}