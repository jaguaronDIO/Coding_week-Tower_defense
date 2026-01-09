package dungeon_manager.gameFactory;

import dungeon_manager.back.Game;
import dungeon_manager.back.Global;
import dungeon_manager.back.Mappy;
import dungeon_manager.back.Waves;
import dungeon_manager.back.posable.Objective;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.spawner.SbireSpawner;
import dungeon_manager.back.posable.spawner.Spawner;
import dungeon_manager.back.posable.spawner.StagiaireSpawner;
import dungeon_manager.back.posable.trap.Caltrop;
import dungeon_manager.back.posable.trap.Landmine;
import dungeon_manager.back.posable.trap.SpikeTrap;
import dungeon_manager.back.posable.trap.Trap;
import dungeon_manager.back.posable.turret.*;
import dungeon_manager.back.shop.Shop;
import dungeon_manager.back.unit.Hero.Hero;
import dungeon_manager.back.unit.Hero.Corpo;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class GameFactoryLevel2 implements GameFactory {
    private Mappy mappy;
    private Shop shop;
    private ArrayList<Waves> waves;
    private ArrayList<Integer> timers;
    private ArrayList<Posable> posables;

    public GameFactoryLevel2(){
        this.waves = new ArrayList<>();
        this.timers = new ArrayList<>();
        this.posables = new ArrayList<>();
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
        game.getCombatManager().initialiseCombatManager(mappy);
        game.setPosables(posables);
        game.getCombatManager().setObjective(mappy.getOldTech());
        return game;
    };

    @Override
    public void createMap(){
        Mappy map = new Mappy();
        map.setEntrance(0,0);
        map.setOldTech(Global.mapNblines-1,4);
        for(int i = 0; i < Global.mapNblines; i++){
            for(int j = 5; j < Global.mapNbCol; j++){
                if((i >= 3)||(j < Global.mapNbCol - 3)){
                    map.setConstructible(i,j,false);
                    map.setCase(i,j,new Wall());
                }
            }
        }
        for(int i = 0 ; i < 2; i++){
            for(int j = Global.mapNbCol - 2 ; j < Global.mapNbCol; j++){
                StagiaireSpawner s = new StagiaireSpawner(2);
                s.upgrade();
                s.upgrade();
                map.setCase(i,j,s);
                posables.add(s);
            }
        }
        map.setConstructible(1,1,false);
        MachineGunTurret mtg = new MachineGunTurret(2);
        map.setCase(1,1,mtg);
        posables.add(mtg);
        this.mappy = map;
    };

    @Override
    public void createShop(){
        SpikeTrap spikeTrap = new SpikeTrap(2);
        Caltrop  caltrop = new Caltrop(2);
        Wall wall = new Wall();
        Posable[] buy = new  Posable[3];
        buy[0] = spikeTrap;
        buy[1] = caltrop;
        buy[2] = wall;
        this.shop = new Shop(0,buy);

    };

    @Override
    public Waves createWave(int nb_wave,int[] Entrance){
        Waves waves = new Waves();
        Hero Johny = new Corpo("Corpo",Global.getCaseUpLeft(Entrance));
        ArrayList<int[]> info;
        ArrayList<Hero> hero_wave;

        switch(nb_wave){
            case 0:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                info.add(new int[]{5,0});
                info.add(new int[]{5,Global.baseCooldown*12});
                info.add(new int[]{10,Global.baseCooldown*12});
                break;

            case 1:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                info.add(new int[]{15,0});
                info.add(new int[]{5,Global.baseCooldown*2});
                info.add(new int[]{12,Global.baseCooldown*12});
                info.add(new int[]{8,Global.baseCooldown});
                break;

            default:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                info.add(new int[]{15,0});
                info.add(new int[]{5,Global.baseCooldown*2});
                info.add(new int[]{12,Global.baseCooldown*2});
                info.add(new int[]{8,Global.baseCooldown*4});
                info.add(new int[]{5,Global.baseCooldown*2});
                break;
        }
        waves.setHeros(hero_wave);
        waves.setNbSpawnAndCooldown(info);
        return waves;
    };

    @Override
    public void createWaves(){
        this.timers.add(Global.secondCooldown*99999);
        this.timers.add(Global.secondCooldown*40);
        this.timers.add(Global.secondCooldown*20);
        for(int i=0;i<3;i++){
            this.waves.add(createWave(i,this.mappy.getEntrances().get(0)));
        }
    };
}
