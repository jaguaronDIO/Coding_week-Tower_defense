package dungeon_manager.back.shop;

import dungeon_manager.back.Global;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.turret.Turret;


import java.util.ArrayList;
import java.util.Arrays;

public class Shop implements ShopInterface{

    private int money;
    private boolean[][][] CaseAccess;
    private Posable[] shop;
    
    public Shop(int money,Posable[] shop) {
        this.money = money;
        this.shop = shop;
        this.CaseAccess = new boolean[Global.mapNblines][Global.mapNbCol][shop.length];
        for (int i = 0; i < Global.mapNblines; i++) {
            for (int j = 0; j < Global.mapNbCol; j++) {
                Arrays.fill(CaseAccess[i][j],true);
            }
        }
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
    
    public void setShop(ArrayList<Posable> shop) {
        this.shop = new Posable[shop.size()];
        for (int i = 0; i < shop.size(); i++) {
            this.shop[i] = shop.get(i);
        }
        this.CaseAccess = new boolean[Global.mapNblines][Global.mapNbCol][this.shop.length];
        for (int i = 0; i < Global.mapNblines; i++) {
            for (int j = 0; j < Global.mapNbCol; j++) {
                Arrays.fill(CaseAccess[i][j],true);
            }
        }


    }

    public Posable[] getOriginalShop(){
        return shop;
    }

    public boolean[][][] getCaseAccess() {
        return CaseAccess;
    }

    public ArrayList<Posable> getShop() {
        return new ArrayList<>(Arrays.asList(this.shop));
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

    public ArrayList<Posable> getCaseShop(int x, int y) {
        ArrayList<Posable> caseShop = new ArrayList<>();
        for (int i = 0; i < this.shop.length; i++) {
            if(CaseAccess[x][y][i]){
                caseShop.add(this.shop[i]);
            }
        }
        return caseShop;
    }

    public ArrayList<Posable> getCaseShop(int x, int y,Posable p) {
        ArrayList<Posable> caseShop = new ArrayList<>();
        if(p == null){
            for (int i = 0; i < this.shop.length; i++) {
                if(CaseAccess[x][y][i]){
                    caseShop.add(this.shop[i]);
                }
            }
            caseShop.removeIf(pos -> (pos instanceof Turret));
        } else if (p instanceof Wall) {
            for (int i = 0; i < this.shop.length; i++) {
                if(CaseAccess[x][y][i]){
                    caseShop.add(this.shop[i]);
                }
            }
            caseShop.removeIf(pos -> !(pos instanceof Turret));
        }
        return caseShop;
    }

    public void setCaseAccessNone(int x, int y) {
         Arrays.fill(CaseAccess[x][y],false);
    }

    public void setCaseAccess(int x, int y,ArrayList<Posable> available) {
        for (int i = 0; i < this.shop.length; i++) {
            CaseAccess[x][y][i] = available.contains(this.shop[i]);
        }
    }

    //Does not set back at true what was false
    public void setCaseAccess(int x, int y,ArrayList<Posable> available,boolean[] right) {
        for (int i = 0; i < this.shop.length; i++) {
            CaseAccess[x][y][i] = (available.contains(this.shop[i]) && right[i]) ;
        }
    }
}
