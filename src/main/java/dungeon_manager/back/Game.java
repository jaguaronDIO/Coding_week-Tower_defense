package dungeon_manager.back;

import dungeon_manager.back.combat.CombatManager;
import dungeon_manager.back.movement.MovementManager;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.spawner.Spawner;
import dungeon_manager.back.posable.trap.SpikeTrap;
import dungeon_manager.back.posable.trap.Trap;
import dungeon_manager.back.posable.turret.MachineGunTurret;
import dungeon_manager.back.posable.turret.Turret;
import dungeon_manager.back.shop.Shop;
import dungeon_manager.back.unit.Hero.Hero;
import dungeon_manager.back.unit.Monster.Monster;

import java.lang.reflect.Type;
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
    private ArrayList<Hero> heroes; //Liste de héros concrètement présent
    private ArrayList<Monster> monsters;
    private ArrayList<Waves> waves;
    private int numWaves;
    private MovementManager movementManager;
    private CombatManager combatManager;
    private boolean inBattle;
    private ArrayList<Integer> timer;
    private int level;
    private boolean win;
    private boolean inWaves;
    private boolean[][][] right;
    private String string;

    public Game() {
        this.PV = 20;
        this.map = new Mappy();
        this.posables = new ArrayList<>();
        this.heroes = new ArrayList<>();
        this.monsters = new ArrayList<>();
        this.waves = new ArrayList<>();
        this.numWaves = 0;
        this.movementManager = new MovementManager();
        this.combatManager = new CombatManager();
        this.inBattle = false;
        this.timer = new ArrayList<>();
        this.level = 1;
        this.win = false;
        this.inWaves = false;
        shop = null;
        this.string = "";
    }

    /* --------------------- getter et setter ------------------------------*/

    public int getStar() {
        if(!this.hasWon()){
            return 0;
        }
        if(PV == 20){
            return 3;
        } else if(PV >= 10){
            return 2;
        } else {
            return 1;
        }
    }

    public String getString() {
        return string;
    }

    public ArrayList<Hero> getProtoHero() {
        if(numWaves < waves.size()){
            return waves.get(numWaves).getHeros();
        }
        return null;
    }

    public void setString(String string) {
        this.string = string;
    }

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

    public void setFirstShop(Shop shop) {
        this.shop = shop;
        this.right =  shop.getCaseAccess();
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

    public ArrayList<Hero> getHeroes() {
        return heroes;
    }

    public void setHeroes(ArrayList<Hero> heroes) {
        this.heroes = heroes;
    }

    public ArrayList<Monster> getMonsters() {
        return monsters;
    }

    public void setMonsters(ArrayList<Monster> monsters) {
        this.monsters = monsters;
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

    public boolean isInBattle() {
        return inBattle;
    }

    public void setInBattle(boolean inBattle) {
        this.inBattle = inBattle;
    }

    public ArrayList<Integer> getAllTimer() { return this.timer;}

    public int getCurentTimer() {
        return timer.get(0);
    }

    public void addTimer(int timer) {
        this.timer.add(timer);
    }

    public void setTimer(ArrayList<Integer> timer) {
        this.timer = timer;
    }



    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public boolean hasWon() {
        return this.win && !this.inBattle;
    }

    public boolean hasLost() {
        return this.PV <= 0;
    }

    public boolean isInWaves() {
        return inWaves;
    }

    public ArrayList<Hero> getHeroesofWaves() {
        return this.waves.get(this.numWaves).getHeros();
    }


    /* ----------------------gestion des heros -------------------------- */

    //TODO gestion des heros (mort)

    // waves -> recoit la liste de prototype de heros
    // game -> contient les vrais heros qui sont cree par la wave

    public void createHero() {
        if(!this.waves.get(numWaves).isFinished()){
            if (this.waves.get(numWaves).getCooldown() == 0) {
                Hero hero = waves.get(numWaves).spawnHero(map.getEntrances().get(0));
                if(hero != null) {
                    heroes.add(hero);
                    combatManager.add(hero);
                    movementManager.setMovements(hero, this.map);
                }

            }
        }
    }

    public void clean() {
        ArrayList<int[]> monster_to_kill = new ArrayList<>();
        ArrayList<Hero> heroes = new ArrayList<>(this.heroes);
        for (Hero hero : heroes) {
            if(hero == null){
                this.heroes.remove(hero);
            } else if(hero.getHealth() <= 0){
                this.heroes.remove(hero);
                this.shop.sell(hero.getvalue());
            }
        }
        ArrayList<Posable> posables = new ArrayList<>(this.posables);
        for(Posable pos : posables) {
            if(pos == null){
                this.posables.remove(pos);
            } else if(pos.isSold()){
                if(pos instanceof Spawner){
                    monster_to_kill.add(pos.getPosition());
                } else if(pos instanceof Wall){
                    combatManager.freeWall(pos.getPosition()[0], pos.getPosition()[1]);
                }
                if(this.map.getCase(pos.getPosition()[0], pos.getPosition()[1]).getPos() == pos){
                    this.Sell(pos.getPosition()[0], pos.getPosition()[1]);
                }
                this.posables.remove(pos);
            }
        }
        ArrayList<Monster> monsters = new ArrayList<>(this.monsters);
        for(Monster monster : monsters) {
            if(monster == null){
                this.monsters.remove(null);
            }
            else if (monster.getHealth() <= 0){
                int[] matricule = monster.getMatricule();
                this.monsters.remove(monster);
                Spawner s = (Spawner) (this.map.getCase(matricule[0],matricule[1]).getPos());
                s.decreaseCurrentMonster();
            } else if(monster_to_kill.contains(monster.getMatricule())){
                monster.setHealth(0);
                this.monsters.remove(monster);
            }
        }
        combatManager.clean();
    }

    public void setHeroesMovements() {
        movementManager.setAllMovements(this.getHeroesofWaves(), map);
    }

    public void moveHeroes() {
        movementManager.move(heroes);
    }


    /* ---------------- gestion de la map --------------------*/

    // quand achat, fait construire par map le posable. Si renvoie vrai, alors dire a shop de modifier argent
    public void Purchase(int x, int y, Posable posable) {
        if (this.shop.checkMoney(posable.getValue())) {
            Posable cp = posable.copy();
            if (this.map.construct(x, y, cp, inBattle)) {
                this.shop.buy(cp.getValue());
                combatManager.add(cp);
                posables.add(cp);
                if (!getHeroesofWaves().isEmpty()){
                    this.movementManager.setAllMovements(this.getHeroesofWaves(), map);
                }
            }
        }
    }

    // quand sell, map fait deconstruire, renvoie -1 si pas vendu, valeur gagne si reussi a vendre, dire a shop l'argent gagne
    public void Sell(int x, int y) {
        int value = this.map.sell(x, y);
        if (value >= 0) {
            this.shop.sell(value);
            this.clean();
            if(!this.getHeroesofWaves().isEmpty()){
                this.movementManager.setAllMovements(this.getHeroesofWaves(), map);

            }
        }
    }

    public ArrayList<Posable> getShoppy(int x, int y) {
        if(!this.map.getCase(x, y).isConstructible()) {
            return new ArrayList<>();
        }
        return this.shop.getCaseShop(x,y,this.map.getCase(x,y).getPos());

    }


    public boolean isDead() {
        return (this.PV <= 0);
    }

    public void beHurt() {
        this.PV -= this.combatManager.hurt_player();
    }

    public void update() {
        this.spawn();
        this.updateWaveTimer();
        this.movementManager.move_monster(this.monsters);
        if (inBattle) {
            this.combatManager.affect_all();
            this.combatManager.proceed_battle();
            this.beHurt();
            this.combatManager.liberate();
            this.combatManager.free();
            this.clean();
            this.movementManager.move(this.heroes);
        }
    }

    public void decreaseWavesCounter() {
        this.waves.get(numWaves).decreaseCooldwn();
    }

    public void decreaseTimer() {
        if (this.timer.isEmpty()) {
            this.win = true;
        } else {
            this.timer.set(0, this.timer.get(0) - 1);
            if (this.timer.get(0) <= 0) {
                this.timer.remove(0);
                this.inBattle = true;
                this.inWaves = true;
            }
        }
    }

    public void updateCurrentWave() {
        if(isInWaves()){
            if(this.numWaves >= this.waves.size()) {
                this.win = true;
            } else {
                if (this.waves.get(numWaves).getCooldown() == 0) {
                    this.createHero();
                    if (this.waves.get(numWaves).isFinished()) {
                        this.numWaves++;
                        this.inWaves = false;
                        if (this.numWaves == this.waves.size()) {
                            this.win = true;

                        }
                    }
                } else {
                    this.decreaseWavesCounter();
                }
            }
        }

    }

    public void updateWaveTimer() {
        if(inBattle) {
            if(inWaves) {
                this.updateCurrentWave();
            } else {
                if(this.heroes.isEmpty()) {
                    this.inBattle = false;
                }
            }
        } else {
            this.decreaseTimer();
        }
    }

    public void goToWave(){
        if(!inBattle) {
            this.timer.set(0,0);
        }
    }

    public ArrayList<Posable> getCaseShop(int x, int y) {
        return this.shop.getCaseShop(x,y);
    }

    public ArrayList<Posable> getCaseShop(int x, int y, Class<?> type) {
        ArrayList<Posable> caseShop = new ArrayList<>(this.shop.getCaseShop(x,y));
        if(type.isInstance(Turret.class)) {
            caseShop.removeIf(pos -> !(pos instanceof Turret));
        } else if(type.isInstance(Wall.class)) {
            caseShop.removeIf(pos -> !(pos instanceof Wall));
        } else if(type.isInstance(Trap.class)) {
            caseShop.removeIf(pos -> !(pos instanceof Trap));
        }
        return caseShop;
    }

    public void spawn(){
        for(Posable pos : posables) {
            if(pos instanceof Spawner) {
                Spawner spawner = (Spawner) pos;
                Monster monster;
                if(!inBattle) {
                    while(spawner.getCurrentMonster() < spawner.getMaxMonster()){
                        monster = spawner.spawn(true);
                        monster.setMatricule(spawner.getPosition());
                        monsters.add(monster);
                        combatManager.add(monster);
                    }
                } else {
                    monster = spawner.spawn();
                    if(monster != null) {
                        monster.setMatricule(spawner.getPosition());
                        monsters.add(monster);
                        combatManager.add(monster);
                    }
                }
            }
        }
    }

    public boolean canUpgrade(int x,int y){
        Case cas = this.map.getCase(x,y);
        Posable pos = cas.getPos();
        if(cas.isConstructible() && pos != null && !(pos instanceof Wall)){
            return pos.getLevel() < pos.getMaxLevel();
        }
        return false;

    }

    public boolean upgrade(int x,int y){
        Posable to_up = this.map.getCase(x,y).getPos();
        if(to_up != null){
            if (this.shop.checkMoney(to_up.getValue()) && to_up.getLevel() < to_up.getMaxLevel()) {
                this.shop.buy(to_up.getValue());
                to_up.upgrade();
                return true;
            }
            return false;
        }
        return false;

    }





}


