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
        game.getCombatManager().setObjective(mappy.getOldTech());
        game.setString("""
    Bienvenue, sous-directeur.
    Ici, vous allez apprendre à mater du "héros" 
    à l'aide de cette magnifique tourelle à disposition !
    
    """);
        return game;
    };

    @Override
    public void createMap(){
        Mappy map = new Mappy();
        map.setEntrance(0,0);
        map.setOldTech(Global.mapNblines-1,4);
        this.mappy = map;
    };

    @Override
    public void createShop(){
        Turret turret = new MachineGunTurret(1);
        Turret leftBaseTurret = new RightBaseTurret(1);
        Trap trap = new SpikeTrap(1);
        Wall wall = new Wall();
        Spawner spawner = new SbireSpawner(1);
        Trap landmine = new Landmine(1);
        Turret rightBaseTurret = new LeftBaseTurret(1);
        Turret upBaseTurret = new UpBaseTurret(1);
        Turret downBaseTurret = new DownBaseTurret(1);
        Spawner spawner2 = new StagiaireSpawner(1);
        Posable[] buy = new  Posable[10];
        buy[0] = turret;
        buy[1] = leftBaseTurret;
        buy[2] = rightBaseTurret;
        buy[3] = upBaseTurret;
        buy[4] = downBaseTurret;
        buy[5] = wall;
        buy[6] = trap;
        buy[7] = landmine;
        buy[8] = spawner;
        buy[9] = spawner2;
        Shop shop = new Shop(Global.baseValue*100,buy);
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
                hero_wave = new ArrayList<Hero>();
                hero_wave.add((Hero) Johny.copy());
                info = new ArrayList<>();
                info.add(new int[]{10,0});
                break;

            case 1:
                hero_wave = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                info = new ArrayList<>();
                info.add(new int[]{10,0});
                hero_wave.add((Hero) Johny.copy());
                info.add(new int[]{15,60});
                break;

            default:
                hero_wave= new ArrayList<>();
                info = new ArrayList<>();
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                hero_wave.add((Hero) Johny.copy());
                info.add(new int[]{10,0});
                info.add(new int[]{15,30});
                info.add(new int[]{15,20});
                break;
        }
        waves.setHeros(hero_wave);
        waves.setNbSpawnAndCooldown(info);
        return waves;
    };

    @Override
    public void createWaves(){
        this.timers.add(Global.secondCooldown*999);
        this.timers.add(Global.secondCooldown*40);
        this.timers.add(Global.secondCooldown*5);
        for(int i=0;i<3;i++){
            this.waves.add(createWave(i,this.mappy.getEntrances().get(0)));
        }
    };
}
