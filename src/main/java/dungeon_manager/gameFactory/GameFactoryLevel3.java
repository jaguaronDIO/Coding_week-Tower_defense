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

public class GameFactoryLevel3 implements GameFactory {
    private Mappy mappy;
    private Shop shop;
    private ArrayList<Waves> waves;
    private ArrayList<Integer> timers;
    private ArrayList<Posable> posables;

    public GameFactoryLevel3(){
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
        for(int i = 2; i < Global.mapNblines; i++){
            for(int j = 0; j < Global.mapNbCol-3; j++){
                    map.setConstructible(i,j,false);
                    map.setCase(i,j,new Wall());
            }
        }
        map.setConstructible(1,1,false);
        MachineGunTurret mtg = new MachineGunTurret(3);
        map.setCase(1,1,mtg);
        posables.add(mtg);
        map.setConstructible(1,1,false);
        SpikeTrap sp = new SpikeTrap(3);
        map.setCase(1,Global.mapNbCol-2,sp);
        posables.add(sp);
        Wall w = new Wall();
        w.setValue(Global.baseValue*10);
        map.setCase(1,0,w);
        posables.add(w);

        this.mappy = map;
    };

    @Override
    public void createShop(){
        RocketTurret mtg = new RocketTurret(3);
        LeftBaseTurret lt =  new LeftBaseTurret(3);
        UpBaseTurret up =  new UpBaseTurret(3);
        Landmine lm = new Landmine(3);
        Caltrop cal = new Caltrop(3);
        StagiaireSpawner  stag = new StagiaireSpawner(3);
        SbireSpawner  sb = new SbireSpawner(3);
        Wall wall = new Wall();

        Posable[] buy = new  Posable[8];
        buy[0] = mtg;
        buy[1] = up;
        buy[2] = lt;
        buy[3] = lm;
        buy[4] = cal;
        buy[5] = stag;
        buy[6] = sb;
        buy[7] = wall;

        this.shop = new Shop(Global.baseValue*13,buy);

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
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) Johny.copy());
                info.add(new int[]{25,0});
                info.add(new int[]{12,Global.baseCooldown*12});
                info.add(new int[]{17,Global.secondCooldown*8});
                info.add(new int[]{12,Global.baseCooldown*6});
                break;

            case 1:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) jsp.copy());
                hero_wave.add((Hero) jsp.copy());
                hero_wave.add((Hero) jsp.copy());
                hero_wave.add((Hero) jsp.copy());
                info.add(new int[]{10,0});
                info.add(new int[]{12,Global.secondCooldown*4});
                info.add(new int[]{16,Global.secondCooldown*6});
                info.add(new int[]{14,Global.baseCooldown*4});
                break;

            default:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) jsp.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Edg.copy());
                hero_wave.add((Hero) jsp.copy());
                hero_wave.add((Hero) Johny.copy());
                info.add(new int[]{21,0});
                info.add(new int[]{17,Global.baseCooldown*2});
                info.add(new int[]{14,Global.secondCooldown*6});
                info.add(new int[]{16,Global.baseCooldown*8});
                info.add(new int[]{14,Global.secondCooldown*8});
                info.add(new int[]{24,Global.baseCooldown*8});
                info.add(new int[]{35,Global.secondCooldown*6});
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
