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
import dungeon_manager.back.unit.Hero.Stan;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class GameFactoryLevelAll implements GameFactory {
    private Mappy mappy;
    private Shop shop;
    private ArrayList<Waves> waves;
    private ArrayList<Integer> timers;
    private ArrayList<Posable> posables;

    public GameFactoryLevelAll(){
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
        map.setOldTech(Global.mapNblines-1,Global.mapNbCol-1);
        this.mappy = map;
    };

    @Override
    public void createShop(){
        MachineGunTurret mtg = new MachineGunTurret(3);
        RocketTurret rt =  new RocketTurret(3);
        LeftBaseTurret lt =  new LeftBaseTurret(3);
        UpBaseTurret up =  new UpBaseTurret(3);
        DownBaseTurret dw = new DownBaseTurret(3);
        RightBaseTurret r = new RightBaseTurret(3);
        SbireSpawner  sb = new SbireSpawner(3);
        StagiaireSpawner  stag = new StagiaireSpawner(3);
        Landmine  landmine = new Landmine(3);
        Caltrop caltrop = new Caltrop(3);
        SpikeTrap spikeTrap = new SpikeTrap(3);
        Wall wall = new Wall();

        Posable[] buy = new  Posable[12];
        buy[0] = lt;
        buy[1] = dw;
        buy[2] = r;
        buy[3] = up;
        buy[4] = mtg;
        buy[5] = rt;
        buy[6] = sb;
        buy[7] = stag;
        buy[8] = landmine;
        buy[9] = caltrop;
        buy[10] = spikeTrap;
        buy[11] = wall;
        this.shop = new Shop(Global.baseValue*25,buy);
        System.out.println(this.shop.getShop().get(0).getMaxLevel());

    };

    @Override
    public Waves createWave(int nb_wave,int[] Entrance){
        Waves waves = new Waves();
        Hero Johny = new Corpo("Corpo",Global.getCaseUpLeft(Entrance));
        Hero Edg = new Merc("Merc",Global.getCaseUpLeft(Entrance));
        Hero jsp = new Stan("Stan",Global.getCaseUpLeft(Entrance));
        ArrayList<int[]> info;
        ArrayList<Hero> hero_wave;

        switch(nb_wave){
            case 0:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) jsp.copy());
                info.add(new int[]{20,0});
                info.add(new int[]{30,Global.baseCooldown*12});
                info.add(new int[]{11,Global.baseCooldown*12});
                break;

            case 1:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) jsp.copy());
                hero_wave.add((Hero) Johny.copy());
                info.add(new int[]{15,0});
                info.add(new int[]{21,Global.baseCooldown*2});
                info.add(new int[]{11,Global.baseCooldown*12});
                info.add(new int[]{9,Global.baseCooldown});
                break;

            default:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                for(int i=2;i<=nb_wave;i++){
                    hero_wave.add((Hero) Edg.copy());
                    hero_wave.add((Hero) jsp.copy());
                    hero_wave.add((Hero) Edg.copy());
                    hero_wave.add((Hero) jsp.copy());
                    hero_wave.add((Hero) Edg.copy());
                    hero_wave.add((Hero) jsp.copy());
                    hero_wave.add((Hero) Johny.copy());
                    info.add(new int[]{8*i,0});
                    info.add(new int[]{11*i,Global.baseCooldown*2});
                    info.add(new int[]{8*i,Global.baseCooldown*2});
                    info.add(new int[]{20*i,Global.baseCooldown*16});
                    info.add(new int[]{7*i,Global.baseCooldown*2});
                    info.add(new int[]{11*i,Global.baseCooldown*2});
                    info.add(new int[]{8*i,Global.baseCooldown*2});
                }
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
        for(int i=0;i<8;i++){
            this.timers.add(Global.secondCooldown*20);
            this.waves.add(createWave(i+2,this.mappy.getEntrances().get(0)));
        }
    };
}
