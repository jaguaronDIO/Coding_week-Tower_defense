package main.java.dungeon_manager.back;

import main.java.dungeon_manager.back.combat.CombatManager;
import main.java.dungeon_manager.back.movement.MovementManager;
import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.SpikeTrap;
import main.java.dungeon_manager.back.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.back.shop.Shop;
import main.java.dungeon_manager.back.unit.Hero;

import java.util.ArrayList;
import java.util.HashMap;

public class Game {
    // chef d'orchestre
    // en suivant les regles, game doit tout faire pour que ça fonctionne (aura des appels par actions joueur et gameplay)
    // a etat construction (pas vague, pas combat), etat combat (limite construction, vaque en cours)
    // demande au mvt manager chemin prevu des heros
    // mode combat : gere vague et combat en sous-traitant, mais doit dire quand spawn, down cooldown, appelle combat manager
    // update appele a chaque seconde pour faire instance mvt et combat, baisser cooldown
    // ptt temps different pour attend update et spawn
    // sait quand le joueur vend et la redonner au shop
    // gere PV joueur (sous traite changement a combat manager)
    // savoir quelle case est selectionnee et faire le lien avec le shop
    // score ?
    // savoir quel hero est mort
    private int PV;
    private Mappy map;
    private Shop shop;
    private ArrayList<Posable> posables;
    private ArrayList<Hero> heroes;
    private ArrayList<Waves> waves;
    private int numWaves;
    private MovementManager movementManager;
    private CombatManager combatManager;

    public Game() {
        this.PV = 20; //TODO reflechir si on le garde comme ca
        this.map = new Mappy();
        this.posables = new ArrayList<>();
        this.heroes = new ArrayList<>();
        this.waves = new ArrayList<>();
        this.numWaves = 0;
        this.movementManager = new MovementManager();
        this.combatManager = new CombatManager();
        MachineGunTurret mgt = new MachineGunTurret(1);
        Wall E = new Wall();
        SpikeTrap spikeTrap = new SpikeTrap(1);
        HashMap<String, ArrayList<Posable>> shopItems = new HashMap<>();
        ArrayList<Posable> Turrets = new ArrayList<>();
        Turrets.add(mgt);
        shopItems.put("Turrets", Turrets);
        ArrayList<Posable> Traps = new ArrayList<>();
        Traps.add(spikeTrap);
        shopItems.put("Traps", Traps);
        ArrayList<Posable> Walls = new ArrayList<>();
        Walls.add(E);
        shopItems.put("Walls", Walls);
        shop = new Shop(100, shopItems);
    }

    /* --------------------- getter et setter ------------------------------*/

    public int getPV() {
        return PV;
    }

    public void setPV(int PV) {
        this.PV = PV;
    }

    public Mappy getMap() {
        return map;
    }

    public void setMap(Mappy map) {
        this.map = map;
    }

    public Shop getShop() {
        return shop;
    }

    public void setShop(Shop shop) {
        this.shop = shop;
    }

    public ArrayList<Posable> getPosables() {
        return posables;
    }

    public void setPosables(ArrayList<Posable> posables) {
        this.posables = posables;
    }

    public ArrayList<Hero> getHeroes(ArrayList<Hero> heroes) {
        return heroes;
    }

    public void setHeroes(ArrayList<Hero> heroes) {
        this.heroes = heroes;
    }

    public ArrayList<Waves> getWaves() {
        return this.waves;
    }

    public void setWaves(ArrayList<Waves> waves) {
        this.waves = waves;
    }

    public int getNumWaves() {
        return numWaves;
    }

    public void setNumWaves(int numWaves) {
        this.numWaves = numWaves;
    }

    public MovementManager getMovementManager() {
        return movementManager;
    }

    public void setMovementManager(MovementManager movementManager) {
        this.movementManager = movementManager;
    }

    public CombatManager getCombatManager() {
        return this.combatManager;
    }

    public void setCombatManager(CombatManager combatManager) {
        this.combatManager = combatManager;
    }

    /* ----------------------gestion des heros -------------------------- */

    //TODO gestion des heros (mort)

    // waves -> recoit la liste de prototype de heros
    // game -> contient les vrais heros qui sont cree par la wave
    public void createHeroes() {
        // on cree les heros par waves, en admettant que le timer est bon
        int nbHeroesCreate = this.getWaves().get(numWaves).getSpawn();
        for (int i = 0; i < nbHeroesCreate; i=i+1) {
            heroes.add(waves.get(numWaves).spawnHero(map.getEntrances().getFirst()));
        }
    }

    public void removeDeadHeros() {
        combatManager.clean();
    }

    public void setHeroesMovements() {
        movementManager.setAllMovements(heroes, map);
    }

    public void moveHeroes() {
        movementManager.move(heroes);
    }


    /* ---------------- gestion de la map --------------------*/

    // quand achat, fait construire par map le posable. Si renvoie vrai, alors dire a shop de modifier argent
    public void DoAPurchase(int x, int y, Posable posable) {
        boolean check = this.map.construct(x, y, posable);
        if (check) {
            this.shop.buy(posable.getValue());
            combatManager.add(posable);
        }
    }

    // quand sell, map fait deconstruire, renvoie -1 si pas vendu, valeur gagne si reussi a vendre, dire a shop l'argent gagne
    public void DoASale(int x, int y) {
        int value = this.map.sell(x,y);
        if (value > 0) {
            this.shop.sell(value);
            combatManager.clean();
        }
    }


    //TODO gestion de la vie du joueur
    public boolean isDead() {
        return (this.PV <= 0);
    }
}
