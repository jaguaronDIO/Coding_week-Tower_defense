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
import dungeon_manager.back.unit.Hero.Merc;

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
                s.setValue(Global.baseValue*8);
                map.setCase(i,j,s);
                posables.add(s);
            }
        }
        map.setConstructible(1,1,false);
        MachineGunTurret mtg = new MachineGunTurret(4);
        map.setCase(1,1,mtg);
        posables.add(mtg);
        this.mappy = map;
    };

    @Override
    public void createShop(){
        DownBaseTurret dtm = new DownBaseTurret(2);
        RightBaseTurret rtm = new RightBaseTurret(2);
        SpikeTrap spikeTrap = new SpikeTrap(2);
        Caltrop  caltrop = new Caltrop(2);
        SbireSpawner  sb = new SbireSpawner(2);
        Wall wall = new Wall();
        Posable[] buy = new  Posable[6];
        buy[0] = dtm;
        buy[1] = rtm;
        buy[2] = spikeTrap;
        buy[3] = caltrop;
        buy[4] = sb;
        buy[5] = wall;
        this.shop = new Shop(0,buy);

    };

    @Override
    public Waves createWave(int nb_wave,int[] Entrance){
        Waves waves = new Waves();
        Hero Johny = new Corpo("Corpo",Global.getCaseUpLeft(Entrance));
        Hero Edg = new Merc("Merc",Global.getCaseUpLeft(Entrance));
        ArrayList<int[]> info;
        ArrayList<Hero> hero_wave;

        switch(nb_wave){
            case 0:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                info.add(new int[]{10,0});
                info.add(new int[]{12,Global.baseCooldown*12});
                info.add(new int[]{20,Global.baseCooldown*12});
                info.add(new int[]{8,Global.baseCooldown*3});
                break;

            case 1:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) Edg.copy());
                info.add(new int[]{15,0});
                info.add(new int[]{5,Global.baseCooldown*2});
                info.add(new int[]{12,Global.secondCooldown*4});
                info.add(new int[]{8,Global.baseCooldown*4});
                break;

            default:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Edg.copy());
                info.add(new int[]{15,0});
                info.add(new int[]{12,Global.baseCooldown*2});
                info.add(new int[]{5,Global.baseCooldown*2});
                info.add(new int[]{15,Global.secondCooldown*4});
                info.add(new int[]{5,Global.baseCooldown*2});
                info.add(new int[]{14,Global.baseCooldown*2});
                info.add(new int[]{12,Global.baseCooldown*2});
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
