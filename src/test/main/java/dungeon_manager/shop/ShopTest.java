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
    Posable[] shopItems;

    @BeforeEach
    void setUp() {
        mgt = new MachineGunTurret(1);
        E = new Wall();
        spikeTrap = new SpikeTrap(1);
        shopItems = new Posable[3];
        shopItems[0] = E;
        shopItems[1] = spikeTrap;
        shopItems[2] = mgt;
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
        ArrayList<Posable> shopItems = new ArrayList<Posable>();
        shopItems.add(E);
        shop.setShop(shopItems);
        assertTrue(shop.getShop().contains(E), "Shop should contain Walls");
        assertEquals(1, shop.getShop().size(), "Shop should only contain Walls");
        assertEquals(1,shop.getCaseShop(0,0).size(), "The Shop Linked to a Case should contain maximum as much items as the global shop");
    }

    @Test
    @DisplayName("Should say if something is buyable")
    void canBuy() {
        shop.setMoney(10);
        assertFalse(shop.checkMoney(mgt.getValue()));
    }


}