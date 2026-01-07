package test;

import main.java.dungeon_manager.back.Mappy;
import main.java.dungeon_manager.back.posable.Objective;
import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.SpikeTrap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MappyTest {
    private Mappy mappy;
    private Wall wall;

    @BeforeEach
    void setUp(){
        wall = new Wall();
        mappy = new Mappy();
        mappy.setEntrance(0,0);
        mappy.setOld_tech(0,2);
        for(int i = 0; i < 3; i++){
            mappy.setCase(i,3,wall);
            mappy.setConstructible(i,3,false);
        }
        for(int j=0; j < 3; j++){
            mappy.setCase(2,j,wall);
            mappy.setConstructible(2,j,false);

        }
        mappy.setCase(1,2,new SpikeTrap(1));
        mappy.setConstructible(1,2,false);
    }

    @Test
    void correctInfo(){
        assertTrue(mappy.correctInfo());
        mappy.setCase(0,0,wall);
        assertFalse(mappy.correctInfo());
        mappy.setCase(0,0,new Objective("Entrance"));
        assertTrue(mappy.correctInfo());
    }

    @Test
    void isValid(){
        assertTrue(mappy.isValid());
        mappy.setCase(0,1,wall);
        mappy.setCase(1,1,wall);
        assertFalse(mappy.isValid());
    }

    @Test
    void isValidtrue(){
        assertTrue(mappy.isValid(true));
        mappy.setCase(0,0,null);
        assertFalse(mappy.isValid(true));
        assertTrue(mappy.isValid());
    }

    @Test
    void construct(){
        assertFalse((mappy.construct(0,0,wall)));
        assertNotNull((mappy.getCase(0,0)));
        assertTrue(mappy.construct(0,1,wall));
        assertFalse(mappy.construct(1,1,wall));
        assertTrue(mappy.sell(0,1) > -1);
        assertEquals(-1, mappy.sell(0, 1));
        assertTrue(mappy.construct(1,1,wall));
        assertTrue(mappy.construct(0,1,new SpikeTrap(1)));
        assertEquals(-1, mappy.sell(1,2));

    }

    @Test
    void setEntrance(){
        mappy.setEntrance(0,1);
        assertTrue(mappy.isValid());
        assertEquals(2,mappy.getEntrances().size());
        mappy.setEntrance(0,4);
        assertFalse(mappy.isValid());
        assertEquals(3,mappy.getEntrances().size());
    }

    @Test
    void setOld_tech(){
        mappy.setOld_tech(0,4);
        assertTrue(mappy.isValid());
        mappy.setCase(0,1,wall);
        mappy.setCase(1,1,wall);
        assertFalse(mappy.isValid());
        mappy.setOld_tech(0,1);
        assertFalse(mappy.isValid());
    }
}