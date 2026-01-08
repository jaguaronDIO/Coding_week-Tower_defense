package dungeon_manager.back.combat;

import dungeon_manager.back.posable.Objective;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.trap.Trap;
import dungeon_manager.back.posable.turret.Turret;
import dungeon_manager.back.unit.Hero;

import java.util.ArrayList;
import java.util.List;

import static dungeon_manager.back.Global.getCaseFromHeroPos;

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
    }

    public void affect(Turret turret,Hero hero) {
        if(this.vacant_turrets.contains(turret) && this.heroes.contains(hero)) {
            this.vacant_turrets.remove(turret);
            Shoot shoot = new Shoot(turret,hero);
            this.battle.add(shoot);
        }
    }

    public ArrayList<Hero> all_in_range(Turret turret) {
        ArrayList<Hero> heros = new ArrayList<>();
        int[] turret_pos = turret.getUnitPosition();
        for (Hero hero : heroes) {
            int[] hero_pos = hero.getPosition();
            if(Math.sqrt((turret_pos[0] - hero_pos[0])^2 + (turret_pos[1] - hero_pos[1])^2) < turret.getRange()){
                heros.add(hero);
            }
        }
        return heros;
    }


public Hero to_shoot(Turret turret) {
    ArrayList<Hero> heroes = this.all_in_range(turret);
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
    this.affect_all();
    for(Shoot shoot : battle) {
        if(shoot.turret.isActive() && !shoot.turret.isSold()){
            System.out.println(shoot.hero.getHealth());
            shoot.hero.setHealth(shoot.hero.getHealth() - shoot.turret.attack());
            System.out.println(shoot.hero.getHealth());
        }
    }
//        for (Hero h : heroes){
//            System.out.println(h.getHealth());
//        }
    this.liberate();
}

public int hurt_player(){
        int dmg = 0;
        for(Hero hero : heroes ) {
            if(hero.getHealth() > 0){
                if(objective.getPosition()[0] == getCaseFromHeroPos(hero.getPosition())[0] && objective.getPosition()[1] == getCaseFromHeroPos(hero.getPosition())[1] ){
                    hero.setHealth(0);
                    hero.setValue(0);
                    dmg++;
                }
            }
        }
        return dmg;
}









}