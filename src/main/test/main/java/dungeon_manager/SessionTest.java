package main.java.dungeon_manager;

import dungeon_manager.back.Game;
import dungeon_manager.back.Session;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SessionTest {
    private Session session;
    private Game game;

    @BeforeEach
    void setUp() {
        session = new Session();
        game = session.createGame();
    }

    @Test
    void UnlockLevel() {
        session.play();
        //session.finish(3,0);
        Assertions.assertEquals(1,session.getLevel());
        Assertions.assertEquals(3,session.getStars()[0]);
        Assertions.assertEquals(0,session.getStars()[1]);
        Assertions.assertEquals(-1,session.getStars()[2]);
    }

    @Test
    void DoesNotUnlockLevelIfNotPlaying() {
        //session.finish(3,0);
        Assertions.assertEquals(0,session.getLevel());
        Assertions.assertEquals(0,session.getStars()[0]);
        Assertions.assertEquals(-1,session.getStars()[1]);
    }

    @Test
    void UnlockLevelIfSet() {
        session.setLevel(12);
        for(int i = 0; i<session.getStars().length;i++){
            Assertions.assertEquals(0,session.getStars()[i]);
        }
    }

    @Test
    void DoesNotAlwaysUnlockLevel() {
        session.setLevel(3);
        session.play();
        //session.finish(3,0);
        Assertions.assertEquals(3,session.getLevel());
        Assertions.assertEquals(3,session.getStars()[0]);
        Assertions.assertEquals(-1,session.getStars()[4]);
    }

    @Test
    void DoesNotAlwaysUpdateStars() {
        session.play();
        //session.finish(3,0);
        session.play();
        //session.finish(1,0);
        Assertions.assertEquals(3,session.getStars()[0]);
    }

    @Test
    void DoesNotLevelUpIfLevelTooHigh() {
        session.setLevel(4);
        session.play();
        //session.finish(3,4);
        Assertions.assertEquals(4,session.getLevel());
    }
}