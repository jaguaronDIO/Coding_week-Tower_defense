package dungeon_manager.back.combat;

import dungeon_manager.back.Global;
import dungeon_manager.back.Mappy;
import dungeon_manager.back.posable.Objective;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.trap.Trap;
import dungeon_manager.back.posable.turret.Turret;
import dungeon_manager.back.unit.Hero.Hero;
import dungeon_manager.back.unit.Monster.Monster;
import dungeon_manager.back.unit.Unit;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

import static dungeon_manager.back.Global.getCaseFromHeroPos;

public class CombatManager {
    private List<Turret> vacant_turrets;
    private List<Hero> heroes;
    private List<Monster> monsters;
    private List<Shoot> battle;
    private List<Fight> fights;
    private List<Trap> traps;
    private Objective objective;
    private boolean[][] walls;

    public CombatManager() {
        vacant_turrets = new ArrayList<>();
        heroes = new ArrayList<>();
        battle = new ArrayList<>();
        traps = new ArrayList<>();
        monsters = new ArrayList<>();
        fights = new ArrayList<>();
        walls = new boolean[Global.mapNblines][Global.mapNbCol];
        objective = null;
    }

    public void setObjective(Objective obj){
        if(objective == null && obj.getType().equals("OldTech")){
            objective = obj;
        }
    }

    public void initialiseCombatManager(Mappy  mappy){
        for(int i = 0; i<Global.mapNblines;i++){
            for(int j = 0; j<Global.mapNbCol;j++){
                this.add(mappy.getCase(i,j).getPos());
            }
        }
    }

    public void add(Hero hero) {
        heroes.add(hero);
    }

    public void add(Monster monster) {
        monsters.add(monster);
    }

    public void add(Objective obj) {};

    public void add(Wall w) {
        int[] pos = w.getPosition();
        walls[pos[0]][pos[1]] = true;
    };

    public void freeWall(int x, int y) {
        walls[x][y] = false;
    }

    public boolean isBlocked(int x, int y) {
        if(x >= Global.mapNblines || x < 0 || y >= Global.mapNbCol|| y < 0){
            return true;
        } else {
            return walls[x][y];
        }
    }

    public void add(Trap trap) {
        traps.add(trap);
    };

    public void add(Turret turret) {
            vacant_turrets.add(turret);

    }

    public void add(Posable posable) {
        if(posable == null || posable instanceof Objective) return;
        if (posable instanceof Turret) {
            add((Turret) posable);
        } else if (posable instanceof Trap) {
            add((Trap) posable);
        } else if (posable instanceof Objective) {
            add((Objective) posable);
        } else if (posable instanceof Wall) {
            add((Wall)  posable);
        }
    }



    public void remove(Hero hero) {
        heroes.remove(hero);
    }

    public void remove(Posable pos) {
        if (pos instanceof Turret) {
            vacant_turrets.remove((Turret) pos);
        }
    }

    public List<Turret> get_vacant_turrets() {
        return vacant_turrets;
    }

    public List<Hero> get_heroes() {
        return heroes;
    }

    public List<Trap> get_traps() {
        return traps;
    }
    public Objective getObjective() {
        return objective;
    }


    public void liberate(Turret turret) {
        List<Shoot> battle_copy = new ArrayList<>(battle);
        for(Shoot shoot  : battle_copy) {
            if(shoot.turret == turret) {
                this.liberate(shoot,true);
            }
        }
    }

    public void liberate(Turret turret, boolean forced){
        List<Shoot> battle_copy = new ArrayList<>(battle);
        if(!forced) {
            for(Shoot shoot  : battle_copy) {
                if(shoot.turret == turret) {
                    this.liberate(shoot,true);
                }
            }
        } else {
            this.liberate(turret);
        }
    }


    public void liberate(Hero hero) {
        List<Shoot> battle_copy = new ArrayList<>(battle);
        for(Shoot shoot  : battle_copy) {
            if(shoot.hero == hero) {
                this.liberate(shoot,true);
            }
        }
    }

    public void liberate(Hero hero, boolean forced){
        List<Shoot> battle_copy = new ArrayList<>(battle);
        if(!forced) {
            for(Shoot shoot  : battle_copy) {
                if(shoot.hero == hero) {
                    this.liberate(shoot);
                }
            }
        } else {
            this.liberate(hero,false);
        }
    }

    public void liberate(Shoot shoot) {
        if (shoot.hero == null || shoot.hero.getHealth() <= 0) {
            this.liberate(shoot, true);
        } else if (shoot.turret == null || !shoot.turret.isActive() || shoot.turret.isSold() ) {
            this.liberate(shoot, true);
        } else {
            int[] turret_pos = Global.getCaseCenter(shoot.turret.getPosition());
            int[] hero_pos = shoot.hero.getPosition();
            if (Math.sqrt((turret_pos[0] - hero_pos[0]) ^ 2 + (turret_pos[1] - hero_pos[1]) ^ 2) >= shoot.turret.getRange()) {
                this.liberate(shoot, true);
            }
        }

    }


    //Note : le liberate de base d'un shoot est à false car de base, sans plus d'informations, on ne veut pas libérer le shoot.
    //Cependant, pour libérer une tourelle ou un héros, en général, si on le demande, on se fiche de l'état du héros ou de la tourelle correspondante, on veut que ce dernier soit libérer point.
    public void liberate(Shoot shoot, boolean forced){
        if(forced){
            if(shoot.turret != null && !shoot.turret.isSold()) {
                vacant_turrets.add(shoot.turret);
            }
            battle.remove(shoot);
        } else {
            this.liberate(shoot);
        }

    }

    public void liberate(boolean forced){
        List<Shoot> battle_copy = new ArrayList<>(battle);
        if(forced){
            for(Shoot shoot : battle_copy){
                this.liberate(shoot);
            }
        } else {
            this.liberate();
        }

    }

    public void liberate(){
        List<Shoot> battle_copy = new ArrayList<>(battle);
        for(Shoot shoot : battle_copy){
            if(shoot.hero == null || shoot.hero.getHealth() <= 0){
                this.liberate(shoot,true);
            } else if(shoot.turret == null || !shoot.turret.isActive() || shoot.turret.isSold()) {
                this.liberate(shoot,true);
            } else {
                int[] turret_pos =  Global.getCaseCenter(shoot.turret.getPosition());
                int[] hero_pos = shoot.hero.getPosition();
                if (Math.sqrt(Math.pow(turret_pos[0] - hero_pos[0],2) + Math.pow(turret_pos[1] - hero_pos[1],2)) >= shoot.turret.getRange()) {
                    this.liberate(shoot,true);
                }
            }
        }

    }

    public void free(){
        ArrayList<Fight> fights = new ArrayList<>(this.fights);
        for(Fight fight : fights){
            if(fight.hero.getHealth() <= 0 || fight.monster.getHealth() <= 0){
                fight.hero.setInCombat(false);
                fight.monster.setInCombat(false);
                this.fights.remove(fight);
            }
        }
    }

    public void clean() {
        vacant_turrets.remove(null);
        vacant_turrets.removeIf(Posable::isSold);
        heroes.remove(null);
        heroes.removeIf(hero -> hero.getHealth() <= 0);
        traps.remove(null);
        traps.removeIf(trap -> trap.isSold());
        monsters.removeIf(monster -> monster == null || monster.getHealth() <= 0);

    }

    public void affect(Turret turret,Hero hero) {
        if(this.vacant_turrets.contains(turret) && this.heroes.contains(hero)) {
            this.vacant_turrets.remove(turret);
            Shoot shoot = new Shoot(turret,hero);
            this.battle.add(shoot);
        }
    }

    public void affect(Monster monster,Hero hero) {
        if(this.monsters.contains(monster) && this.heroes.contains(hero)) {
            Fight fight = new Fight(monster,hero);
            monster.setInCombat(true);
            hero.setInCombat(true);
            this.fights.add(fight);
        }
    }

    public boolean in_range(Unit atk, Unit df) {
        int[] pos = atk.getPosition();
        int[] df_pos = df.getPosition();
        return (Math.sqrt(Math.pow(pos[0] - df_pos[0],2)+Math.pow(pos[0] - df_pos[0],2))<atk.getRange());
    }

    public ArrayList<Hero> all_hero_in_range(int[] pos, int range) {
        ArrayList<Hero> heros = new ArrayList<>();
        for (Hero hero : heroes) {
            if(hero.getHealth()>0){
                int[] hero_pos = hero.getPosition();
                if((Math.sqrt(Math.pow(pos[0] - hero_pos[0],2) + Math.pow(pos[1] - hero_pos[1],2)) < range)){
                    heros.add(hero);
                }
            }
        }
        return heros;
    }

    public ArrayList<Hero> all_hero_in_directional_range(int[] pos, int direction, int range) {
        ArrayList<Hero> heros = new ArrayList<>();
        for (Hero hero : heroes) {
            if (hero.getHealth() > 0) {
                int[] hero_pos = hero.getPosition();
                switch (direction) {
                    case 2 :
                        if((hero_pos[0] <= pos[0])&&(pos[0] - hero_pos[0] <= range)&&(Global.getCaseFromHeroPos(pos)[1] == Global.getCaseFromHeroPos(hero_pos)[1])){
                            boolean flag = true;
                            for(int i = Global.getCaseFromHeroPos(hero_pos)[0];i<Global.getCaseFromHeroPos(pos)[0];i++){
                                if(this.isBlocked(i,Global.getCaseFromHeroPos(pos)[1])){
                                    flag = false;
                                }
                            }
                            if(flag){
                                heros.add(hero);
                            }
                        }
                        break;
                    case 3 :
                        if((hero_pos[0] >= pos[0])&&(hero_pos[0] - pos[0] <= range)&&(Global.getCaseFromHeroPos(pos)[1] == Global.getCaseFromHeroPos(hero_pos)[1])){
                            boolean flag = true;
                            for(int i = Global.getCaseFromHeroPos(hero_pos)[0];i>Global.getCaseFromHeroPos(pos)[0];i--){
                                if(this.isBlocked(i,Global.getCaseFromHeroPos(pos)[1])){
                                    flag = false;
                                }
                            }
                            if(flag){
                                heros.add(hero);
                            }
                        }
                        break;
                    case 0 :
                        if((hero_pos[1] <= pos[1])&&(pos[1] - hero_pos[1] <= range)&&(Global.getCaseFromHeroPos(pos)[0] == Global.getCaseFromHeroPos(hero_pos)[0])){
                            boolean flag = true;
                            for(int i = Global.getCaseFromHeroPos(hero_pos)[1];i<Global.getCaseFromHeroPos(pos)[1];i++){
                                if(this.isBlocked(Global.getCaseFromHeroPos(pos)[0],i)){
                                    flag = false;
                                }
                            }
                            if(flag){
                                heros.add(hero);
                            }
                        }
                        break;
                    case 1 :
                        if((hero_pos[1] >= pos[1])&&(hero_pos[1] -pos [1] <= range)&&(Global.getCaseFromHeroPos(pos)[0] == Global.getCaseFromHeroPos(hero_pos)[0])){
                            boolean flag = true;
                            for(int i = Global.getCaseFromHeroPos(hero_pos)[1];i>Global.getCaseFromHeroPos(pos)[1];i--){
                                if(this.isBlocked(Global.getCaseFromHeroPos(pos)[0],i)){
                                    flag = false;
                                }
                            }
                            if(flag){
                                heros.add(hero);
                            }
                        }
                        break;

                }
            }
        }
        return heros;
    }

    public ArrayList<Monster> all_monster_in_range(int[] pos, int range) {
        ArrayList<Monster> monsters = new ArrayList<>();
        for (Monster monster : monsters) {
            if(monster.getHealth() > 0){
                int[] monster_pos = monster.getPosition();
                if((Math.sqrt(Math.pow(pos[0] - monster_pos[0],2) + Math.pow(pos[1] - monster_pos[1],2)) < range)){
                    monsters.add(monster);
                }
            }
        }
        return monsters;
    }

    public Hero to_fight(Monster monster){
        ArrayList<Hero> heroes = this.all_hero_in_range(monster.getPosition(), monster.getTriggerRange());
        if(heroes.isEmpty()){
            return null;
        }
        Hero my_hero = heroes.get(0);
        for(Hero hero : heroes) {
            if(hero.getDist() < my_hero.getDist()){
                my_hero = hero;
            }
        }
        return my_hero;
    }

    public Monster to_fight(Hero hero){
        ArrayList<Monster> monsters = this.all_monster_in_range(hero.getPosition(), hero.getTriggerRange());
        if(monsters.isEmpty()){
            return null;
        }
        Monster my_monster = monsters.get(0);
        int[] my_monster_pos = my_monster.getPosition();
        int[] monster_pos = my_monster.getPosition();
        int[] pos = hero.getPosition();
        for(Monster monster : monsters) {
            if((Math.sqrt(Math.pow(pos[0] - monster_pos[0],2) + Math.pow(pos[1] - monster_pos[1],2)) < (Math.sqrt(Math.pow(pos[0] - my_monster_pos[0],2) + Math.pow(pos[1] - my_monster_pos[1],2))))){
                my_monster = monster;
            }
        }
        return my_monster;
    }



public Hero to_shoot(Turret turret) {
    ArrayList<Hero> heroes;
    if(turret.getDirection() <= -1){
        heroes = this.all_hero_in_range(Global.getCaseCenter(turret.getPosition()), turret.getRange());
    } else {
        heroes = this.all_hero_in_directional_range(Global.getCaseCenter(turret.getPosition()), turret.getRange(),turret.getDirection());

    }
    if(heroes.isEmpty()){
        return null;
    }
    Hero my_hero = heroes.get(0);
    for(Hero hero : heroes) {
        if(hero.getDist() < my_hero.getDist()){
            my_hero = hero;
        }
    }
    return my_hero;
}

public void affect_all(){
    ArrayList<Turret> turrets = new ArrayList<>(vacant_turrets);
        for(Turret turret : turrets) {
            if(turret.isActive() && !turret.isSold()) {
                Hero hero = this.to_shoot(turret);
                if(hero != null) {
                    this.affect(turret,hero);
                }
            }
        }
        for(Hero hero : heroes) {
            if(!hero.isInCombat()){
                Monster monster = this.to_fight(hero);
                if(monster != null) {
                    this.affect(monster,hero);
                }
            }
        }
    for(Monster monster : monsters) {
        if(!monster.isInCombat()){
            Hero hero = this.to_fight(monster);
            if(hero != null) {
                this.affect(monster, hero);
            }
        }
    }
}

public void trap_all(){
    for(Trap trap : traps) {
        boolean flag = false;
        int value = trap.attack();
            for(Hero hero : heroes) {
                if(Global.getCaseFromHeroPos(hero.getPosition())[0] == trap.getPosition()[0] && Global.getCaseFromHeroPos(hero.getPosition())[1] == trap.getPosition()[1] ) {
                    flag = true;
                    hero.setHealth(hero.getHealth() - value);
                    trap.affect(hero);
                }
            }
            trap.act(flag);
        }
}

public void act(boolean inBatlle){
        if(!inBatlle){
            for(Trap trap : traps) {
                trap.act(false);
            }
        }
}


public void proceed_battle(){
        for(Shoot shoot : battle) {
            if(shoot.turret.isActive() && !shoot.turret.isSold()){
                int value = shoot.turret.attack();
                if(shoot.turret.getAtkRange() == 0){
                    shoot.hero.setHealth(shoot.hero.getHealth() - value);
                    shoot.turret.affect(shoot.hero);
                } else {
                    ArrayList<Hero> to_atk = all_hero_in_range(shoot.hero.getPosition(),shoot.turret.getAtkRange());
                    for(Hero hero : to_atk) {
                        hero.setHealth(hero.getHealth() - value);
                        shoot.turret.affect(hero);

                    }
                }
            }
        }
        for(Fight fight : fights) {
            if(fight.hero.getHealth() > 0 && fight.monster.getHealth() > 0) {
                if(this.in_range(fight.monster,fight.hero)){
                    fight.hero.setHealth(fight.hero.getHealth() - fight.monster.attack());
                } else {
                    this.moveTo(fight.monster,fight.hero.getPosition());
                }
                if(this.in_range(fight.hero,fight.monster)) {
                    fight.monster.setHealth(fight.monster.getHealth() - fight.hero.attack());
                } else {
                    this.moveTo(fight.hero,fight.hero.getPosition());
                }
            }
        }
        this.trap_all();

}



public int hurt_player(){
        int dmg = 0;
        for(Hero hero : heroes ) {
            if(hero.getHealth() > 0){
                if(objective.getPosition()[0] == getCaseFromHeroPos(hero.getPosition())[0] && objective.getPosition()[1] == getCaseFromHeroPos(hero.getPosition())[1] ){
                    hero.setHealth(0);
                    hero.setValue(0);
                    dmg+= hero.get_damage_base();
                }
            }
        }
        return dmg;
}

public void moveTo(Unit unit, int[] dest) {
    int[] position = unit.getPosition();
        if(unit.getCurrentCooldown() == 0){
            if(position[0] < dest[0]){
                position[0]++;
                unit.setDirection(Global.Bas);
            } else if(position[0] > dest[0]){
                position[0]--;
                unit.setDirection(Global.Haut);

            }
            if(position[1] < dest[1]){
                position[1]++;
                unit.setDirection(Global.Droite);

            } else if(position[1] > dest[1]){
                position[1]--;
                unit.setDirection(Global.Gauche);
            }
            unit.resetCooldown();
            unit.setPosition(position);
        } else {
            unit.decreaseCooldown();
        }

        }

}







