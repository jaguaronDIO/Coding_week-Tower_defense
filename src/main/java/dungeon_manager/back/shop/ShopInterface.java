package main.java.dungeon_manager.back.shop;

public interface ShopInterface {

    void buy(int money);
    void sell(int money);
    void setMoney(int money);
    int getMoney();

}
