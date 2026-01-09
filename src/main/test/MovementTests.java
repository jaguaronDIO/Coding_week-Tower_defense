import dungeon_manager.back.Global;
import dungeon_manager.back.Mappy;
import dungeon_manager.back.movement.MovementManager;
import dungeon_manager.back.movement.ShortestPathStrategy;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.unit.Hero.Hero;
import dungeon_manager.back.unit.Hero.Corpo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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
            mappy.setEntrance(0, 0);
            mappy.setOldTech(9, 9);
        }

        @Test
        @DisplayName("Straight horizontal path")
        void testStraightHorizontalPath() {
            ArrayList<int[]> movements = strategy.getMovements(0, 5, 5, 5, mappy);
            assertNotNull(movements);
            assertFalse(movements.isEmpty());

            int[] expected = Global.getCaseCenter(new int[]{5,5});
            assertEquals(1, movements.size());
            assertEquals(0, movements.get(0)[0]); // x-axis
            assertEquals(expected[0], movements.get(0)[1]); // x-target
        }

        @Test
        @DisplayName("Straight vertical path")
        void testStraightVerticalPath() {
            ArrayList<int[]> movements = strategy.getMovements(5, 0, 5, 10, mappy);
            assertNotNull(movements);
            assertFalse(movements.isEmpty());

            int[] expected = Global.getCaseCenter(new int[]{5,10});
            assertEquals(1, movements.size());
            assertEquals(1, movements.get(0)[0]); // y-axis
            assertEquals(expected[1], movements.get(0)[1]); // y-target
        }

        @Test
        @DisplayName("L-shaped path")
        void testLShapedPath() {
            ArrayList<int[]> movements = strategy.getMovements(0, 0, 5, 10, mappy);
            assertNotNull(movements);
            assertTrue(movements.size() >= 2);

            for (int[] move : movements) {
                assertTrue(move[0] == 0 || move[0] == 1);
            }
        }

        @Test
        @DisplayName("Start equals target")
        void testSameStartAndEnd() {
            ArrayList<int[]> movements = strategy.getMovements(5, 5, 5, 5, mappy);
            assertNotNull(movements);
            assertTrue(movements.isEmpty(), "No movements should be generated when start equals target");
        }

        @Test
        @DisplayName("Out of bounds start")
        void testOutOfBoundsStart() {
            assertNull(strategy.getMovements(-1, 5, 5, 5, mappy));
        }

        @Test
        @DisplayName("Out of bounds target")
        void testOutOfBoundsTarget() {
            assertNull(strategy.getMovements(5, 5, 20, 5, mappy));
        }

        @Test
        @DisplayName("Non-walkable start or target")
        void testNonWalkable() {
            mappy.setCase(0,0,new Wall());
            assertNull(strategy.getMovements(0,0,5,5,mappy));

            mappy.setCase(0,0,null); // reset
            mappy.setCase(5,5,new Wall());
            assertNull(strategy.getMovements(0,0,5,5,mappy));
        }

        @Test
        @DisplayName("Path around obstacles")
        void testPathAroundObstacle() {
            mappy.setCase(5,10,new Wall());
            mappy.setCase(5,11,new Wall());
            ArrayList<int[]> movements = strategy.getMovements(4,10,6,11,mappy);
            assertNotNull(movements);
            assertFalse(movements.isEmpty());
        }

        @Test
        @DisplayName("Path length matches movement distance")
        void testPathMovementConsistency() {
            ArrayList<int[]> path = strategy.getPath(0,0,5,0,mappy);
            ArrayList<int[]> movements = strategy.getMovements(0,0,5,0,mappy);
            assertNotNull(path);
            assertNotNull(movements);

            int totalDistance = Math.abs(movements.get(0)[1] - Global.getCaseCenter(new int[]{0,0})[0]);
            assertEquals((path.size()-1)*Global.CaseWidth, totalDistance);
        }

        @Test
        @DisplayName("Movements always target case centers")
        void testMovementTargetsCaseCenters() {
            ArrayList<int[]> movements = strategy.getMovements(0,0,3,4,mappy);
            for (int[] m : movements) {
                assertEquals(Global.CaseWidth/2, m[1] % Global.CaseWidth);
            }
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
            mappy.setEntrance(0,0);
            mappy.setOldTech(9,9);
        }

        @Test
        @DisplayName("Set movements for single hero")
        void testSetMovementsForSingleHero() {
            Hero hero = new Corpo("Corpo", new int[]{0,0});
            hero.setMovementStrategy(new ShortestPathStrategy());
            heroes.add(hero);
            movementManager.setAllMovements(heroes,mappy);

            assertNotNull(hero.getMovements());
            assertFalse(hero.getMovements().isEmpty());
        }

        @Test
        @DisplayName("Hero moves one step")
        void testMoveHeroOneStep() {
            Hero hero = new Corpo("Corpo", new int[]{5,10});
            ArrayList<int[]> movements = new ArrayList<>();
            movements.add(new int[]{0,8});
            hero.setMovements(movements);
            heroes.add(hero);

            int initialCooldown = hero.getCurrentCooldown();
            movementManager.move(heroes);
            assertEquals(initialCooldown-1, hero.getCurrentCooldown());
            assertEquals(10, hero.getPosition()[1]);
        }

        @Test
        @DisplayName("Hero reaches final target")
        void testHeroReachesTarget() {
            Hero hero = new Corpo("Corpo", Global.getCaseCenter(new int[]{0,0}));
            hero.setMovementStrategy(new ShortestPathStrategy());
            heroes.add(hero);
            movementManager.setAllMovements(heroes,mappy);

            while (!hero.getMovements().isEmpty()) {
                movementManager.move(heroes);
            }

            int[] expected = Global.getCaseCenter(new int[]{9,9});
            assertArrayEquals(expected, hero.getPosition());
        }

        @Test
        @DisplayName("Hero switches movement segment correctly")
        void testSwitchToNextMovementSegment() {
            Hero hero = new Corpo("Corpo", new int[]{5,10});
            ArrayList<int[]> movements = new ArrayList<>();
            movements.add(new int[]{0,6});
            movements.add(new int[]{1,15});
            hero.setMovements(movements);
            heroes.add(hero);
            while (hero.getCurrentCooldown() != 0){
                movementManager.move(heroes);
            }
            movementManager.move(heroes);
            assertEquals(6, hero.getPosition()[0]);
            assertEquals(10, hero.getPosition()[1]);
            while (hero.getCurrentCooldown() != 0){
                movementManager.move(heroes);
            }
            movementManager.move(heroes);
            assertEquals(6, hero.getPosition()[0]);
            assertEquals(11, hero.getPosition()[1]);
        }

        @Test
        @DisplayName("Hero does not move when in combat")
        void testNoMoveWhenInCombat() {
            Hero hero = new Corpo("Corpo", new int[]{5,10});
            ArrayList<int[]> movements = new ArrayList<>();
            movements.add(new int[]{0,7});
            hero.setMovements(movements);
            hero.setInCombat(true);
            heroes.add(hero);

            int[] initial = hero.getPosition().clone();
            movementManager.move(heroes);
            assertArrayEquals(initial, hero.getPosition());
        }

        @Test
        @DisplayName("Multiple heroes move correctly")
        void testMoveMultipleHeroes() {
            Hero hero1 = new Corpo("H1", new int[]{5,10});
            Hero hero2 = new Corpo("H2", new int[]{3,5});
            hero1.setMovements(new ArrayList<>(){{ add(new int[]{0,7}); }});
            hero2.setMovements(new ArrayList<>(){{ add(new int[]{1,10}); }});
            heroes.add(hero1); heroes.add(hero2);

            int[] pos1 = hero1.getPosition().clone();
            int[] pos2 = hero2.getPosition().clone();
            while (hero1.getCurrentCooldown() != 0){
                movementManager.move(heroes);
            }
            movementManager.move(heroes);

            assertTrue(pos1[0] != hero1.getPosition()[0] || pos1[1] != hero1.getPosition()[1]);
            assertTrue(pos2[0] != hero2.getPosition()[0] || pos2[1] != hero2.getPosition()[1]);
        }

        @Test
        @DisplayName("Hero moves backwards if target behind")
        void testMoveBackwards() {
            Hero hero = new Corpo("Corpo", new int[]{8,10});
            ArrayList<int[]> movements = new ArrayList<>();
            movements.add(new int[]{0,3});
            hero.setMovements(movements);
            heroes.add(hero);
            while (hero.getCurrentCooldown() != 0){
                movementManager.move(heroes);
            }
            movementManager.move(heroes);
            assertEquals(7, hero.getPosition()[0]);
        }
    }

    @Nested
    @DisplayName("MovementManager setMovements Method Tests")
    class SetMovementsTest {

        private MovementManager movementManager;
        private Mappy mappy;
        private Hero hero;

        @BeforeEach
        void setUp() {
            movementManager = new MovementManager();
            mappy = new Mappy();
            mappy.setEntrance(0, 0);
            mappy.setOldTech(9, 9);

            hero = new Corpo("Corpo", new int[]{0, 0});
            hero.setMovementStrategy(new ShortestPathStrategy());
        }

        @Test
        @DisplayName("Should set movements and distance for hero")
        void testSetMovementsNormal() {
            movementManager.setMovements(hero, mappy);

            assertNotNull(hero.getMovements(), "Movements should not be null");
            assertFalse(hero.getMovements().isEmpty(), "Movements should not be empty");
            assertTrue(hero.getDist() > 0, "Dist should be set to path length");
        }

        @Test
        @DisplayName("Hero already at target")
        void testHeroAtTarget() {
            hero = new Corpo("Corpo", Global.getCaseCenter(new int[]{9, 9}));
            hero.setMovementStrategy(new ShortestPathStrategy());

            movementManager.setMovements(hero, mappy);

            assertNotNull(hero.getMovements(), "Movements should not be null");
            assertTrue(hero.getMovements().isEmpty(), "Movements should be empty if hero is already at target");
            assertEquals(0, hero.getDist(), "Dist should be 0 when hero is at target");
        }

        @Test
        @DisplayName("Path around obstacle")
        void testBlockedPath() {
            // Block a vertical corridor leaving a valid detour
            for (int y = 1; y < Global.mapNbCol - 1; y++) {
                mappy.setCase(5, y, new Wall());
            }

            movementManager.setMovements(hero, mappy);

            assertNotNull(hero.getMovements(), "Movements should not be null");
            assertFalse(hero.getMovements().isEmpty(), "Movements should exist even with obstacles");
            assertTrue(hero.getDist() > 0, "Dist should reflect detour path length");
        }

        @Test
        @DisplayName("Start not walkable")
        void testStartNotWalkable() {
            mappy.setCase(0, 0, new Wall());

            movementManager.setMovements(hero, mappy);

            assertNotNull(hero.getMovements(), "Movements should never be null");
            assertTrue(hero.getMovements().isEmpty(), "Movements should be empty if start is not walkable");
            assertEquals(0, hero.getDist(), "Dist should be 0 if no path is possible");
        }

        @Test
        @DisplayName("Target not walkable")
        void testTargetNotWalkable() {
            mappy.setCase(9, 9, new Wall());

            movementManager.setMovements(hero, mappy);

            assertNotNull(hero.getMovements(), "Movements should never be null");
            assertTrue(hero.getMovements().isEmpty(), "Movements should be empty if target is not walkable");
            assertEquals(0, hero.getDist(), "Dist should be 0 if no path is possible");
        }
    }

    @Nested
    @DisplayName("MovementManager getPaths Tests")
    class GetPathsTest {

        private MovementManager movementManager;
        private Mappy mappy;
        private ArrayList<Hero> heroes;

        @BeforeEach
        void setUp() {
            movementManager = new MovementManager();
            mappy = new Mappy();
            heroes = new ArrayList<>();

            // Valid map setup
            mappy.setEntrance(0, 0);
            mappy.setOldTech(9, 9);
        }

        @Test
        @DisplayName("Should return paths for multiple heroes")
        void testMultipleHeroes() {
            Hero hero1 = new Corpo("Hero1", new int[]{0, 0});
            Hero hero2 = new Corpo("Hero2", new int[]{5, 5});
            Hero hero3 = new Corpo("Hero3", new int[]{9, 0});

            hero1.setMovementStrategy(new ShortestPathStrategy());
            hero2.setMovementStrategy(new ShortestPathStrategy());
            hero3.setMovementStrategy(new ShortestPathStrategy());

            heroes.add(hero1);
            heroes.add(hero2);
            heroes.add(hero3);

            List<ArrayList<int[]>> paths = movementManager.getPaths(heroes, mappy);

            assertEquals(3, paths.size());

            // Verify each path is not null and has at least one step
            for (ArrayList<int[]> path : paths) {
                assertNotNull(path);
                assertFalse(path.isEmpty());
            }

            // Verify first hero path starts at hero's position
            int[] firstStep = paths.get(0).get(0);
            assertEquals(0, firstStep[0]);
            assertEquals(0, firstStep[1]);

            // Verify last hero path ends at target (old_tech)
            ArrayList<int[]> lastHeroPath = paths.get(2);
            int[] lastStep = lastHeroPath.get(lastHeroPath.size() - 1);
            assertEquals(mappy.getOldTechPos()[0], lastStep[0]);
            assertEquals(mappy.getOldTechPos()[1], lastStep[1]);
        }



        @Test
        @DisplayName("Should handle empty hero list")
        void testEmptyHeroList() {
            List<ArrayList<int[]>> paths = movementManager.getPaths(heroes, mappy);

            assertNotNull(paths);
            assertTrue(paths.isEmpty(), "Paths should be empty for empty hero list");
        }
    }



}
