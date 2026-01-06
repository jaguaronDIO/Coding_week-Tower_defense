package main.java.dungeon_manager.back.shop;

public class CanBuy {

    private Shop shop;

    public CanBuy(Shop shop) {
        this.shop = shop;
    }

    public boolean checkMoney(int money) {
        if (shop.money - money  > 0){
            shop.buy(money);
            return true;
        } else {
            System.out.println("Pas assez d'argent");
            // à remplacer par un observer
            return false;
        }
    }
}
