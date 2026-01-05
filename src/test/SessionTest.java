package test;

import main.java.dungeon_manager.back.Session;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SessionTest {
    private Session session;

    @BeforeEach
    void setUp() {
        session = new Session();
    }

    @Test
    void UnlockLevel() {
        session.play();
        session.finish(3,0);
        assertEquals(1,session.getLevel());
        assertEquals(3,session.getStars()[0]);
        assertEquals(0,session.getStars()[1]);
        assertEquals(-1,session.getStars()[2]);
    }

}