package main.java.dungeon_manager.back.combat;

import main.java.dungeon_manager.back.posable.Objective;
import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.Trap;
import main.java.dungeon_manager.back.posable.turret.Turret;
import main.java.dungeon_manager.back.unit.Hero;

import java.util.ArrayList;
import java.util.List;

import static main.java.dungeon_manager.back.Global.getCaseFromHeroPos;

public class CombatManager {
    private List<Turret> vacant_turrets;
    private List<Hero> vacant_heroes;
    private List<Shoot> battle;
    private List<Trap> traps;
    private Objective objective;

    public CombatManager() {
        vacant_turrets = new ArrayList<>();
        vacant_heroes = new ArrayList<>();
        battle = new ArrayList<>();
        traps = new ArrayList<>();
        objective = null;
    }

    public void setObjective(Objective obj){
        if(objective == null && obj.getType().equals("OldTech")){
            objective = obj;
        }
    }

    public void add(Hero hero) {
        vacant_heroes.add(hero);
    }

    public void add(Objective obj) {};

    public void add(Wall w) {};

    public void add(Trap trap) {
        traps.add(trap);
    };

    public void add(Turret turret) {
            vacant_turrets.add(turret);

    }


    public void remove(Hero hero) {
        vacant_heroes.remove(hero);
    }

    public void remove(Posable pos) {
        if (pos instanceof Turret) {
            vacant_turrets.remove((Turret) pos);
        }
    }

    public List<Turret> get_vacant_turrets() {
        return vacant_turrets;
    }

    public List<Hero> get_vacant_heroes() {
        return vacant_heroes;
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
            int[] turret_pos = shoot.turret.getUnitPosition();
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
            if(shoot.hero != null && shoot.hero.getHealth() > 0){
                vacant_heroes.add(shoot.hero);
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
                int[] turret_pos = shoot.turret.getUnitPosition();
                int[] hero_pos = shoot.hero.getPosition();
                if (Math.sqrt((turret_pos[0] - hero_pos[0])^2 + (turret_pos[1] - hero_pos[1])^2) >= shoot.turret.getRange()) {
                    this.liberate(shoot,true);
                }
            }
        }

    }

    public void clean() {
        vacant_turrets.remove(null);
        vacant_turrets.removeIf(Posable::isSold);
        vacant_heroes.remove(null);
        vacant_heroes.removeIf(hero -> hero.getHealth() <= 0);
    }

    public void affect(Turret turret,Hero hero) {
        if(this.vacant_turrets.contains(turret) && this.vacant_heroes.contains(hero)) {
            this.vacant_turrets.remove(turret);
            this.vacant_heroes.remove(hero);
            Shoot shoot = new Shoot(turret,hero);
            this.battle.add(shoot);
        }
    }

    public ArrayList<Hero> all_in_range(Turret turret) {
        ArrayList<Hero> heroes = new ArrayList<>();
        int[] turret_pos = turret.getUnitPosition();
        for (Hero hero : vacant_heroes) {
            int[] hero_pos = hero.getPosition();
            if(Math.sqrt((turret_pos[0] - hero_pos[0])^2 + (turret_pos[1] - hero_pos[1])^2) < turret.getRange()){
                heroes.add(hero);
            }
        }
        return heroes;
    }


public Hero to_shoot(Turret turret) {
    ArrayList<Hero> heroes = this.all_in_range(turret);
    if(heroes.isEmpty()){
        return null;
    }
    Hero my_hero = heroes.getFirst();
    for(Hero hero : heroes) {
        if(hero.getDist() < my_hero.getDist()){
            my_hero = hero;
        }
    }
    return my_hero;
}

public void affect_all(){
        for(Turret turret : vacant_turrets) {
            if(turret.isActive() && !turret.isSold()) {
                Hero hero = this.to_shoot(turret);
                if(hero != null) {
                    this.affect(turret,hero);
                }
            }
        }
}

public void proceed_battle(){
        for(Shoot shoot : battle) {
            if(shoot.turret.isActive() && !shoot.turret.isSold()){
                shoot.hero.setHealth(shoot.hero.getHealth() - shoot.turret.attack());
            }
        }
}

public int hurt_player(List<Hero> heroes){
        int dmg = 0;
        for(Hero hero : heroes ) {
            if(hero.getHealth() > 0){
                if(objective.getPosition()[0] == getCaseFromHeroPos(hero.getPosition())[0] && objective.getPosition()[1] == getCaseFromHeroPos(hero.getPosition())[1] ){
                    hero.setHealth(0);
                    dmg++;
                }
            }
        }
        return dmg;
}









}