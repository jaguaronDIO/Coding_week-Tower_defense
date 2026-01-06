package main.java.dungeon_manager.back.shop;

import main.java.dungeon_manager.back.posable.Posable;

import java.util.HashMap;

public class Shop implements ShopInterface{

    public int money;

    @Override
    public void buy(int money) {
        this.money -= money;
    }

    @Override
    public void sell(int money) {
        this.money += money;
    }
}
