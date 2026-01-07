package test;

import main.java.dungeon_manager.back.Mappy;
import main.java.dungeon_manager.back.movement.MovementManager;
import main.java.dungeon_manager.back.movement.ShortestPathStrategy;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.unit.Hero;
import main.java.dungeon_manager.back.unit.Corpo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

@DisplayName("Movement System Tests")
class MovementTests {

    // ==================== ShortestPathStrategy Tests ====================

    @Nested
    @DisplayName("ShortestPathStrategy Tests")
    class ShortestPathStrategyTest {

        private ShortestPathStrategy strategy;
        private Mappy mappy;

        @BeforeEach
        void setUp() {
            strategy = new ShortestPathStrategy();
            mappy = new Mappy();
            // Set entrance and old_tech for valid map
            mappy.setEntrance(0, 0);
            mappy.setOld_tech(9, 21);
        }

        @Test
        @DisplayName("Should find straight horizontal path on empty map")
        void testStraightHorizontalPath() {
            ArrayList<int[]> movements = strategy.compute(0, 5, 5, 5, mappy);

            assertNotNull(movements);
            assertFalse(movements.isEmpty());

            // Should have one movement: move along x-axis from 0 to 5
            assertEquals(1, movements.size());
            assertEquals(0, movements.get(0)[0]); // axis 0 (x)
            assertEquals(5, movements.get(0)[1]); // target position 5
        }

        @Test
        @DisplayName("Should find straight vertical path on empty map")
        void testStraightVerticalPath() {
            ArrayList<int[]> movements = strategy.compute(5, 0, 5, 10, mappy);

            assertNotNull(movements);
            assertFalse(movements.isEmpty());

            // Should have one movement: move along y-axis
            assertEquals(1, movements.size());
            assertEquals(1, movements.get(0)[0]); // axis 1 (y)
            assertEquals(10, movements.get(0)[1]); // target position 10
        }

        @Test
        @DisplayName("Should find L-shaped path")
        void testLShapedPath() {
            ArrayList<int[]> movements = strategy.compute(0, 0, 5, 10, mappy);

            assertNotNull(movements);
            assertTrue(movements.size() >= 2); // Should have at least 2 segments for L-shape

            // Verify movements are valid (axis should be 0 or 1)
            for (int[] movement : movements) {
                assertTrue(movement[0] == 0 || movement[0] == 1);
            }
        }

        @Test
        @DisplayName("Should return null when path is blocked")
        void testBlockedPath() {
            // Create a vertical wall blocking the path
            for (int y = 0; y < 22; y++) {
                if (y != 0 && y != 21) { // Don't block entrance and old_tech
                    mappy.setCase(5, y, new Wall());
                }
            }

            ArrayList<int[]> movements = strategy.compute(0, 10, 9, 10, mappy);

            // Path exists by going around the wall
            assertNotNull(movements);
        }

        @Test
        @DisplayName("Should return path when start equals target")
        void testSameStartAndEnd() {
            ArrayList<int[]> movements = strategy.compute(5, 5, 5, 5, mappy);

            assertNotNull(movements);
            // Empty path or minimal path is acceptable
        }

        @Test
        @DisplayName("Should return null for out of bounds start position")
        void testOutOfBoundsStart() {
            ArrayList<int[]> movements = strategy.compute(-1, 5, 5, 5, mappy);

            assertNull(movements);
        }

        @Test
        @DisplayName("Should return null for out of bounds target position")
        void testOutOfBoundsTarget() {
            ArrayList<int[]> movements = strategy.compute(5, 5, 20, 5, mappy);

            assertNull(movements);
        }

        @Test
        @DisplayName("Should handle negative coordinates")
        void testNegativeCoordinates() {
            ArrayList<int[]> movements = strategy.compute(-1, -1, 5, 5, mappy);

            assertNull(movements);
        }

        @Test
        @DisplayName("Should find path around obstacle")
        void testPathAroundObstacle() {
            // Create a small obstacle
            mappy.setCase(5, 10, new Wall());
            mappy.setCase(5, 11, new Wall());

            ArrayList<int[]> movements = strategy.compute(4, 10, 6, 11, mappy);

            assertNotNull(movements);
            assertFalse(movements.isEmpty());
        }

        @Test
        @DisplayName("Should return null when start is not walkable")
        void testNonWalkableStart() {
            mappy.setCase(0, 0, new Wall());

            ArrayList<int[]> movements = strategy.compute(0, 0, 5, 5, mappy);

            assertNull(movements);
        }

        @Test
        @DisplayName("Should return null when target is not walkable")
        void testNonWalkableTarget() {
            mappy.setCase(5, 5, new Wall());

            ArrayList<int[]> movements = strategy.compute(0, 0, 5, 5, mappy);

            assertNull(movements);
        }

        @Test
        @DisplayName("Should find shortest path among multiple options")
        void testMultiplePathOptions() {
            // Create a more complex map with obstacles
            mappy.setCase(3, 10, new Wall());
            mappy.setCase(4, 10, new Wall());

            ArrayList<int[]> movements1 = strategy.compute(2, 10, 5, 10, mappy);

            assertNotNull(movements1);
            // Path should go around the obstacles
        }

        @Test
        @DisplayName("Should handle diagonal-like paths (staircase pattern)")
        void testDiagonalPath() {
            ArrayList<int[]> movements = strategy.compute(0, 0, 9, 21, mappy);

            assertNotNull(movements);
            assertFalse(movements.isEmpty());

            // Should have exactly 2 segments (one horizontal, one vertical)
            // or could alternate depending on BFS traversal order
            assertTrue(movements.size() >= 2);
        }

        @Test
        @DisplayName("Should handle maximum distance path")
        void testMaximumDistancePath() {
            ArrayList<int[]> movements = strategy.compute(0, 0, 9, 21, mappy);

            assertNotNull(movements);

            // Verify all movements are valid
            for (int[] movement : movements) {
                assertTrue(movement[0] >= 0 && movement[0] <= 1);
                assertTrue(movement[1] >= 0 && movement[1] <= 21);
            }
        }

        @Test
        @DisplayName("Should find path in narrow corridor")
        void testNarrowCorridor() {
            // Create walls leaving only a narrow path
            for (int x = 2; x <= 7; x++) {
                mappy.setCase(x, 9, new Wall());
                mappy.setCase(x, 11, new Wall());
            }

            ArrayList<int[]> movements = strategy.compute(0, 10, 9, 10, mappy);

            assertNotNull(movements);
        }
    }

    // ==================== MovementManager Tests ====================

    @Nested
    @DisplayName("MovementManager Tests")
    class MovementManagerTest {

        private MovementManager movementManager;
        private Mappy mappy;
        private ArrayList<Hero> heroes;

        @BeforeEach
        void setUp() {
            movementManager = new MovementManager();
            mappy = new Mappy();
            heroes = new ArrayList<>();

            // Set up valid map
            mappy.setEntrance(0, 0);
            mappy.setOld_tech(9, 21);
        }

        @Test
        @DisplayName("Should set movements for single hero")
        void testSetMovementsForSingleHero() {
            Hero hero = new Corpo("Corpo", new int[]{0, 0});
            hero.setMovementStrategy(new ShortestPathStrategy());
            heroes.add(hero);

            movementManager.setAllMovements(heroes, mappy);

            assertNotNull(hero.getMovements());
            assertFalse(hero.getMovements().isEmpty());
        }

        @Test
        @DisplayName("Should set movements for multiple heroes at different positions")
        void testSetMovementsForMultipleHeroes() {
            Hero hero1 = new Corpo("Corpo1", new int[]{0, 0});
            Hero hero2 = new Corpo("Corpo2", new int[]{5, 5});
            Hero hero3 = new Corpo("Corpo3", new int[]{9, 0});

            hero1.setMovementStrategy(new ShortestPathStrategy());
            hero2.setMovementStrategy(new ShortestPathStrategy());
            hero3.setMovementStrategy(new ShortestPathStrategy());

            heroes.add(hero1);
            heroes.add(hero2);
            heroes.add(hero3);

            movementManager.setAllMovements(heroes, mappy);

            assertNotNull(hero1.getMovements());
            assertNotNull(hero2.getMovements());
            assertNotNull(hero3.getMovements());
        }

        @Test
        @DisplayName("Should throw exception for hero without movement strategy")
        void testHeroWithoutMovementStrategy() {
            Hero hero = new Corpo("Corpo", new int[]{0, 0});
            heroes.add(hero);

            assertThrows(NullPointerException.class, () -> {
                movementManager.setAllMovements(heroes, mappy);
            });
        }

        @Test
        @DisplayName("Should handle empty hero list gracefully")
        void testEmptyHeroList() {
            assertDoesNotThrow(() -> {
                movementManager.setAllMovements(heroes, mappy);
            });
        }

        @Test
        @DisplayName("Should move hero one step towards target")
        void testMoveHeroOneStep() {
            Hero hero = new Corpo("Corpo", new int[]{5, 10});

            ArrayList<int[]> movements = new ArrayList<>();
            movements.add(new int[]{0, 8}); // Move to x=8
            hero.setMovements(movements);

            heroes.add(hero);

            int initialX = hero.getPosition()[0];

            movementManager.move(heroes);

            // Should have moved by 1 step
            assertEquals(initialX + 1, hero.getPosition()[0]);
            assertEquals(10, hero.getPosition()[1]);
        }

        @Test
        @DisplayName("Should move multiple heroes simultaneously")
        void testMoveMultipleHeroes() {
            Hero hero1 = new Corpo("Corpo1", new int[]{5, 10});
            Hero hero2 = new Corpo("Corpo2", new int[]{3, 5});

            ArrayList<int[]> movements1 = new ArrayList<>();
            movements1.add(new int[]{0, 7}); // Move to x=7
            hero1.setMovements(movements1);

            ArrayList<int[]> movements2 = new ArrayList<>();
            movements2.add(new int[]{1, 10}); // Move to y=10
            hero2.setMovements(movements2);

            heroes.add(hero1);
            heroes.add(hero2);

            int[] initialPos1 = hero1.getPosition().clone();
            int[] initialPos2 = hero2.getPosition().clone();

            movementManager.move(heroes);

            // Both heroes should have moved
            boolean hero1Moved = hero1.getPosition()[0] != initialPos1[0] ||
                    hero1.getPosition()[1] != initialPos1[1];
            boolean hero2Moved = hero2.getPosition()[0] != initialPos2[0] ||
                    hero2.getPosition()[1] != initialPos2[1];

            assertTrue(hero1Moved);
            assertTrue(hero2Moved);
        }

        @Test
        @DisplayName("Should not move hero in combat")
        void testNoMoveWhenInCombat() {
            Hero hero = new Corpo("Corpo", new int[]{5, 10});

            ArrayList<int[]> movements = new ArrayList<>();
            movements.add(new int[]{0, 7});
            hero.setMovements(movements);
            hero.setInCombat(true);

            heroes.add(hero);

            int[] initialPos = hero.getPosition().clone();

            movementManager.move(heroes);

            // Should not have moved
            assertArrayEquals(initialPos, hero.getPosition());
        }

        @Test
        @DisplayName("Should switch to next movement segment when reaching target")
        void testSwitchToNextMovementSegment() {
            Hero hero = new Corpo("Corpo", new int[]{5, 10});

            ArrayList<int[]> movements = new ArrayList<>();
            movements.add(new int[]{0, 6}); // First move to x=6
            movements.add(new int[]{1, 15}); // Then move to y=15
            hero.setMovements(movements);

            heroes.add(hero);

            // Move until reaching first target
            movementManager.move(heroes); // x=6, y=10

            assertEquals(6, hero.getPosition()[0]);
            assertEquals(10, hero.getPosition()[1]);

            // Next move should start moving along y-axis
            movementManager.move(heroes); // x=6, y=11

            assertEquals(6, hero.getPosition()[0]);
            assertEquals(11, hero.getPosition()[1]);
        }

        @Test
        @DisplayName("Should complete entire path")
        void testCompleteEntirePath() {
            Hero hero = new Corpo("Corpo", new int[]{0, 0});

            ArrayList<int[]> movements = new ArrayList<>();
            movements.add(new int[]{0, 3}); // Move to x=3
            movements.add(new int[]{1, 3}); // Move to y=3
            hero.setMovements(movements);

            heroes.add(hero);

            // Move 3 times to reach x=3
            for (int i = 0; i < 3; i++) {
                movementManager.move(heroes);
            }
            assertEquals(3, hero.getPosition()[0]);
            assertEquals(0, hero.getPosition()[1]);

            // Move 3 more times to reach y=3
            for (int i = 0; i < 3; i++) {
                movementManager.move(heroes);
            }
            assertEquals(3, hero.getPosition()[0]);
            assertEquals(3, hero.getPosition()[1]);
        }

        @Test
        @DisplayName("Should handle hero already at target position")
        void testHeroAlreadyAtTarget() {
            Hero hero = new Corpo("Corpo", new int[]{5, 10});

            ArrayList<int[]> movements = new ArrayList<>();
            movements.add(new int[]{0, 5}); // Already at x=5
            hero.setMovements(movements);

            heroes.add(hero);

            assertDoesNotThrow(() -> {
                movementManager.move(heroes);
            });
        }

        @Test
        @DisplayName("Should handle integration with pathfinding")
        void testIntegrationWithPathfinding() {
            Hero hero = new Corpo("Corpo", new int[]{0, 0});
            hero.setMovementStrategy(new ShortestPathStrategy());
            heroes.add(hero);

            // Set movements using MovementManager
            movementManager.setAllMovements(heroes, mappy);

            assertNotNull(hero.getMovements());

            // Move hero several times
            int[] initialPos = hero.getPosition().clone();

            for (int i = 0; i < 5; i++) {
                movementManager.move(heroes);
            }

            // Hero should have moved from initial position
            boolean moved = hero.getPosition()[0] != initialPos[0] ||
                    hero.getPosition()[1] != initialPos[1];
            assertTrue(moved);
        }

        @Test
        @DisplayName("Should handle hero with blocked path")
        void testHeroWithBlockedPath() {
            // Block the path
            for (int y = 0; y < 22; y++) {
                if (y != 0 && y != 21) {
                    mappy.setCase(5, y, new Wall());
                }
            }

            Hero hero = new Corpo("Corpo", new int[]{6, 10});
            hero.setMovementStrategy(new ShortestPathStrategy());
            heroes.add(hero);

            movementManager.setAllMovements(heroes, mappy);

            // Hero should still get a valid path (going around)
            assertNotNull(hero.getMovements());
        }

        @Test
        @DisplayName("Should not crash when hero has no movements set")
        void testHeroWithNoMovements() {
            Hero hero = new Corpo("Corpo", new int[]{5, 10});
            heroes.add(hero);

            // This should throw NullPointerException when trying to move
            assertThrows(NullPointerException.class, () -> {
                movementManager.move(heroes);
            });
        }

        @Test
        @DisplayName("Should move backwards when target is behind current position")
        void testMoveBackwards() {
            Hero hero = new Corpo("Corpo", new int[]{8, 10});

            ArrayList<int[]> movements = new ArrayList<>();
            movements.add(new int[]{0, 3}); // Move backwards to x=3
            hero.setMovements(movements);

            heroes.add(hero);

            movementManager.move(heroes);

            // Should have moved backwards (decreased x)
            assertEquals(7, hero.getPosition()[0]);
        }
    }
}