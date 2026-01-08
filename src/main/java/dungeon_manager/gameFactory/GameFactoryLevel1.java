package main.java.dungeon_manager.gameFactory;

import main.java.dungeon_manager.back.Game;
import main.java.dungeon_manager.back.Global;
import main.java.dungeon_manager.back.Mappy;
import main.java.dungeon_manager.back.Waves;
import main.java.dungeon_manager.back.posable.Objective;
import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.SpikeTrap;
import main.java.dungeon_manager.back.posable.trap.Trap;
import main.java.dungeon_manager.back.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.back.posable.turret.Turret;
import main.java.dungeon_manager.back.shop.Shop;
import main.java.dungeon_manager.back.unit.Corpo;
import main.java.dungeon_manager.back.unit.Hero;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class GameFactoryLevel1 implements GameFactory {
    private Mappy mappy;
    private Shop shop;
    private ArrayList<Waves> waves;
    private ArrayList<Integer> timers;

    public GameFactoryLevel1(){
        this.waves = new ArrayList<>();
        this.timers = new ArrayList<>();
    }

    @Override
    public Game createGame(){
        Game game = new Game();
        this.createMap();
        this.createWaves();
        this.createShop();
        game.setLevel(1);
        game.setMap(mappy);
        game.setWaves(waves);
        game.setFirstShop(shop);
        game.setTimer(timers);
        game.getCombatManager().setObjective(mappy.getOldTech()); //TODO faire proprement avec fonction approprié
        return game;
    };

    @Override
    public void createMap(){
        Mappy map = new Mappy();
        map.setEntrance(0,0);
        map.setOldTech(Global.mapNblines-1,Global.mapNbCol-1);
        this.mappy = map;
    };

    @Override
    public void createShop(){
        Turret turret = new MachineGunTurret(1);
        //Trap trap = new SpikeTrap(1);
        Wall wall = new Wall();
        Posable[] buy = new  Posable[2];
        buy[0] = turret;
        buy[1] = wall;
        Shop shop = new Shop(100,buy);
        this.shop = shop;

    };

    @Override
    public Waves createWave(int nb_wave,int[] Entrance){
        Waves waves = new Waves();
        Hero Johny = new Corpo("Corpo",Global.getCaseUpLeft(Entrance));
        ArrayList<int[]> info;
        ArrayList<Hero> hero_wave;

        switch(nb_wave){
            case 0:
                hero_wave = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                info = new ArrayList<>();
                info.add(new int[]{10,0});
                waves.setHeros(hero_wave);
                waves.setNbSpawnAndCooldown(info);
                return  waves;

            case 1:
                hero_wave = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                info = new ArrayList<>();
                info.add(new int[]{10,0});
                hero_wave.add((Hero) Johny.copy());
                info.add(new int[]{15,60});
                return  waves;

                default:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                    hero_wave.add((Hero) Johny.copy());
                    hero_wave.add((Hero) Johny.copy());
                    info.add(new int[]{10,0});
                    info.add(new int[]{15,30});
                    info.add(new int[]{15,20});
                    return  waves;

        }
    };

    @Override
    public void createWaves(){
        this.timers = new ArrayList<>();
        this.timers.add(9999999);
        this.timers.add(120);
        this.timers.add(80);
        for(int i=0;i<3;i++){
            this.waves.add(createWave(i,this.mappy.getEntrances().get(0)));
        }
    };
}
