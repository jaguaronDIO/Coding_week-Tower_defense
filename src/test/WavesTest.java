package test;

import main.java.dungeon_manager.back.Waves;
import main.java.dungeon_manager.back.unit.Corpo;
import main.java.dungeon_manager.back.unit.Hero;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class WavesTest {
    private Waves wave;

    @BeforeEach
    void setUp() {
        wave = new Waves();
        wave.setCooldownInWaves(0, 10);
        wave.setCooldownInWaves(1, 5);
        wave.setNbSpawnInWaves(0, 3);
        wave.setNbSpawnInWaves(1, 6);
        Corpo Bob = new Corpo("Bob", new int[]{3, 12});
        Corpo Tom = new Corpo("Tom", new int[]{4, 9});
        ArrayList<Hero> heroes = new ArrayList<>();
        heroes.add(Bob);
        heroes.add(Tom);
        wave.setHeros(heroes);
    }

    @Test
    public void testGetter() {
        assertEquals(3, wave.getNbSpawInWaves(0));
        assertEquals(5, wave.getCooldownInWaves(1));
        assertEquals(0, wave.getPartialWave());
    }

    @Test
    public void testSetter() {
        wave.setNbSpawnInWaves(0, 12);
        assertEquals(12, wave.getNbSpawInWaves(0));
        wave.setCooldownInWaves(1, 30);
        assertEquals(30, wave.getCooldownInWaves(1));
    }

    @Test
    public void testSpawnHeroNoTimeForHeros() {
        assertNull(wave.spawnHero(new int[]{0,0}));
    }

    @Test
    public void testSpawnHeroTimeForHeros() {
        wave.setCooldownInWaves(0, 1);
        Hero before = wave.spawnHero(new int[]{0,0});
        wave.decreaseCooldwn();
        assertNull(before);
        Hero after = wave.spawnHero(new int[]{0,0});
        assertNotNull(after);
    }

    @Test
    public void testNumberOfSpawnedHerosInPartialWAve() {
        wave.setCooldownInWaves(0, 0);
        int nbSpawned = 0;
        while (wave.spawnHero(new int[]{0,0}) != null) {
            nbSpawned = nbSpawned + 1;
        }
        assertEquals(3, nbSpawned);
    }

    @Test
    public void testRunningWave() {
        wave.setCooldownInWaves(0, 0);
        while (wave.spawnHero(new int[]{0,0}) != null) {
            assertNotEquals(1, wave.getPartialWave());
        }
        assertEquals(1, wave.getPartialWave());
        assertEquals(5, wave.getCooldown());
        for (int i=0; i<5; i=i+1) {
            wave.decreaseCooldwn();
        }
        assertEquals(0, wave.getCooldown());
        int nbSpawned = 0;
        while (wave.spawnHero(new int[]{0,0}) != null) {
            nbSpawned = nbSpawned + 1;
        }
        assertEquals(6, nbSpawned);
    }
}