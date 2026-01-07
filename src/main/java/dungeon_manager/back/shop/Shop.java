package main.java.dungeon_manager.back.shop;

import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.Trap;
import main.java.dungeon_manager.back.posable.turret.Turret;

import java.util.ArrayList;
import java.util.HashMap;

public class Shop implements ShopInterface{

    private int money;
    
    private HashMap<String, ArrayList<Posable>> shop;
    
    public Shop(int money, HashMap<String, ArrayList<Posable>> shop) {
        this.money = money;
        this.shop = shop;
    }

    @Override
    public void buy(int money) {
        this.money -= money;
    }

    @Override
    public void sell(int money) {
        this.money += money;
    }
    
    public void setMoney(int money) {
        this.money = money;
    }
    
    public int getMoney() {
        return money;
    }
    
    public void setShop(HashMap<String, ArrayList<Posable>> shop) {
        this.shop = shop;
    }

    public HashMap<String, ArrayList<Posable>> getShop() {
        return shop;
    }

    public boolean checkMoney(int money) {
        if (this.money - money  > 0){
            return true;
        } else {
            System.out.println("Pas assez d'argent");
            // à remplacer par un observer
            return false;
        }
    }

    public ArrayList<Posable> getCaseShop(ArrayList<Posable> Posed){
        ArrayList<Posable> caseShop = new ArrayList<>();
        for (Posable p : Posed){
            if (p instanceof Turret || p instanceof Trap) {
                return caseShop;
            }
            if (p instanceof Wall){
                caseShop.addAll(this.shop.get("Turrets"));
                return caseShop;
            }
        }
        caseShop.addAll(this.shop.get("Walls"));
        caseShop.addAll(this.shop.get("Traps"));
        return caseShop;
    }
}
