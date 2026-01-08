package main.java.dungeon_manager.back.combat;

import main.java.dungeon_manager.back.Global;
import main.java.dungeon_manager.back.Mappy;
import main.java.dungeon_manager.back.posable.Objective;
import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.Trap;
import main.java.dungeon_manager.back.posable.turret.Turret;
import main.java.dungeon_manager.back.unit.Hero.Hero;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static main.java.dungeon_manager.back.Global.getCaseFromHeroPos;

public class CombatManager {
    private List<Turret> vacant_turrets;
    private List<Hero> heroes;
    private List<Shoot> battle;
    private List<Trap> traps;
    private Objective objective;

    public CombatManager() {
        vacant_turrets = new ArrayList<>();
        heroes = new ArrayList<>();
        battle = new ArrayList<>();
        traps = new ArrayList<>();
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

    public void add(Objective obj) {};

    public void add(Wall w) {};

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

    public void clean() {
        vacant_turrets.remove(null);
        vacant_turrets.removeIf(Posable::isSold);
        heroes.remove(null);
        heroes.removeIf(hero -> hero.getHealth() <= 0);
        traps.remove(null);
        traps.removeIf(trap -> trap.isSold());
    }

    public void affect(Turret turret,Hero hero) {
        if(this.vacant_turrets.contains(turret) && this.heroes.contains(hero)) {
            this.vacant_turrets.remove(turret);
            Shoot shoot = new Shoot(turret,hero);
            this.battle.add(shoot);
        }
    }

    public ArrayList<Hero> all_in_range(int[] pos, int range) {
        ArrayList<Hero> heros = new ArrayList<>();
        for (Hero hero : heroes) {
            int[] hero_pos = hero.getPosition();
            if((Math.sqrt(Math.pow(pos[0] - hero_pos[0],2) + Math.pow(pos[1] - hero_pos[1],2)) < range)){
                heros.add(hero);
            }
        }
        return heros;
    }


public Hero to_shoot(Turret turret) {
    ArrayList<Hero> heroes = this.all_in_range(Global.getCaseCenter(turret.getPosition()), turret.getRange());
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
}

public void trap_all(){
        for(Trap trap : traps) {
            for(Hero hero : heroes) {
                if(Global.getCaseFromHeroPos(hero.getPosition())[0] == trap.getPosition()[0] && Global.getCaseFromHeroPos(hero.getPosition())[1] == trap.getPosition()[1] ) {
                    hero.setHealth(hero.getHealth() - trap.attack());
                    trap.affect(hero);
                }
            }
        }
}


public void proceed_battle(){
        for(Shoot shoot : battle) {
            if(shoot.turret.isActive() && !shoot.turret.isSold()){
                shoot.hero.setHealth(shoot.hero.getHealth() - shoot.turret.attack());
                shoot.turret.affect(shoot.hero);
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









}