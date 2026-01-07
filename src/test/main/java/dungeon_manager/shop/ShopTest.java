package test.main.java.dungeon_manager.shop;

import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.SpikeTrap;
import main.java.dungeon_manager.back.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.back.shop.Shop;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class ShopTest {

    MachineGunTurret mgt;
    Wall E;
    SpikeTrap spikeTrap;
    Shop shop;
    ArrayList<Posable> Turrets, Walls, Traps;
    HashMap<String, ArrayList<Posable>> shopItems;

    @BeforeEach
    void setUp() {
        mgt = new MachineGunTurret(1);
        E = new Wall();
        spikeTrap = new SpikeTrap(1);
        shopItems = new HashMap<>();
        Turrets = new ArrayList<>();
        Turrets.add(mgt);
        shopItems.put("Turrets", Turrets);
        Traps = new ArrayList<>();
        Traps.add(spikeTrap);
        shopItems.put("Traps", Traps);
        Walls = new ArrayList<>();
        Walls.add(E);
        shopItems.put("Walls", Walls);
        shop = new Shop(100, shopItems);
    }

    @Test
    @DisplayName("Should spend money")
    void buy() {
        shop.buy(10);
        assertEquals(90, shop.getMoney(), "Money should be reduced by 10");
    }

    @Test
    @DisplayName("Should add money")
    void sell() {
        shop.sell(10);
        assertEquals(110, shop.getMoney(), "Money should be increased by 10");
    }

    @Test
    @DisplayName("Should set the player money")
    void setMoney() {
        shop.setMoney(1000);
        assertEquals(1000, shop.getMoney(), "Money should be set to 100");
    }

    @Test
    @DisplayName("Should change the available Items")
    void setShop() {
        HashMap<String, ArrayList<Posable>> shopItems = new HashMap<>();
        ArrayList<Posable> Walls = new ArrayList<>();
        Walls.add(E);
        shopItems.put("Walls", Walls);
        shop.setShop(shopItems);
        assertEquals(Walls, shop.getShop().get("Walls"), "Shop should contain walls");
        assertEquals(1, shop.getShop().size(), "Shop should not contain turrets");
    }

    @Test
    @DisplayName("Should say if something is buyable")
    void canBuy() {
        shop.setMoney(10);
        assertFalse(shop.checkMoney(mgt.getValue()));
    }


    @Test
    void getCaseShop() {
        ArrayList<Posable> Expected = new ArrayList<>();
        assertEquals(Expected, shop.getCaseShop(Turrets), "Case shop should be empty");
        assertEquals(Expected, shop.getCaseShop(Traps), "Case shop should be empty");
        Expected.addAll(Turrets);
        assertEquals(Expected, shop.getCaseShop(Walls), "Case shop should contain machinegun turrets");
        Expected.clear();
        Expected.addAll(Walls);
        Expected.addAll(Traps);
        assertEquals(Expected, shop.getCaseShop(new ArrayList<>()), "Case shop should contain walls and spike trap");
    }
}