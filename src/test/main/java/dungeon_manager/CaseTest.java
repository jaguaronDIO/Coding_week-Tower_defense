package test.main.java.dungeon_manager;

import main.java.dungeon_manager.back.Case;
import main.java.dungeon_manager.back.posable.Objective;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.SpikeTrap;
import main.java.dungeon_manager.back.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.back.posable.turret.Turret;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CaseTest {
    private Case c;

    @BeforeEach
    public void setUp() {
        c = new Case();
    }

    @Test
    void canConstruct() {
        assertNull(c.getPos());
        assertTrue(c.construct(new Wall()));
        assertNotNull(c.getPos());

    }


    @Test
    void cannotalwaysConstruct() {
        assertFalse(c.construct(new MachineGunTurret(1)));
        assertNull(c.getPos());
        c.setConstructible(false);
        assertFalse(c.construct(new Wall()));
        assertNull(c.getPos());
    }

    @Test
    void canConstructTurrel(){
        assertTrue(c.construct(new Wall()));
        assertInstanceOf(Wall.class, c.getPos());
        assertTrue(c.construct(new MachineGunTurret(1)));
        assertInstanceOf(Turret.class, c.getPos());

    }

    @Test
    void cannotConstructonWall(){
        assertTrue(c.construct(new Wall()));
        assertFalse(c.construct(new Wall()));
        assertFalse(c.construct(new SpikeTrap(1)));
        assertInstanceOf(Wall.class, c.getPos());
    }

    @Test
    void canSell() {
        c.construct(new Wall());
        assertTrue(c.sell() > -1);
        assertNull(c.getPos());

    }

    @Test
    void canSellTurret() {
        c.construct(new Wall());
        c.construct(new MachineGunTurret(1));
        assertTrue(c.sell() > -1);
        assertInstanceOf(Wall.class, c.getPos());
        assertTrue(c.sell() > -1);
        assertNull(c.getPos());

    }

    @Test
    void cannotSellNothing(){
        assertEquals(-1, c.sell());
        assertNull(c.getPos());
    }

    @Test
    void cannotalwaysSell(){
        c.construct(new SpikeTrap(1));
        c.setConstructible(false);
        assertEquals(-1, c.sell());
        assertInstanceOf(SpikeTrap.class, c.getPos());
    }

    @Test
    void cannotSellUnsellableObject(){
        c.construct(new Objective("OneTake"));
        assertEquals(-1, c.sell());
        assertInstanceOf(Objective.class, c.getPos());
    }

    @Test
    void crosstest(){
        assertTrue(c.isCrossable());
        c.construct(new SpikeTrap(1));
        assertTrue(c.isCrossable());
        c.sell();
        assertTrue(c.isCrossable());
        c.construct(new Wall());
        assertFalse(c.isCrossable());
        c.construct(new MachineGunTurret(1));
        assertFalse(c.isCrossable());
    }

    //TODO : test pas construire ni vendre mur pendant tatakai

}