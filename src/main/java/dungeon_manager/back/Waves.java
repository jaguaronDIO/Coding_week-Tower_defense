package dungeon_manager.back;

import dungeon_manager.back.unit.Hero.Corpo;
import dungeon_manager.back.unit.Hero.Hero;

import java.util.ArrayList;
import java.util.Random;

public class Waves {
    private ArrayList<Hero> heros; //Liste des protoype de héros //Doivent être en haut à gauche de la case où ils spawnent
    private ArrayList<int[]> nbSpawnAndCooldown; //spawn en 0, cooldown en 1
    private int partialWave;

    public Waves() {
        heros = new ArrayList<>();
        nbSpawnAndCooldown = new ArrayList<>();
        partialWave = 0;
    }

    public boolean isFinished(){
        return partialWave >= heros.size();
    }

    public void setHeros(ArrayList<Hero> heros) {
        this.heros = heros;
    }

    public void addHeros(Hero hero) {
        this.heros.add(hero);
    }

    public ArrayList<Hero> getHeros() {
        return heros;
    }

    public ArrayList<int[]> getnbSpawnAndCooldown() {
        return nbSpawnAndCooldown;
    }

    public void setNbSpawnAndCooldown(ArrayList<int[]> nbSpawnAndCooldown) {
        this.nbSpawnAndCooldown = nbSpawnAndCooldown;
    }

    public int getPartialWave() {
        return partialWave;
    }

    public void setPartialWave(int partialWave) {
        this.partialWave = partialWave;
    }

    public int getNbSpawInWaves(int partialWaves) {
        if  (nbSpawnAndCooldown.size() <= partialWaves) {
            return -1;
        } else {
            return this.nbSpawnAndCooldown.get(partialWaves)[0];
        }
    }

    public int getCooldownInWaves(int partialWaves) {
        if (nbSpawnAndCooldown.size() <= partialWaves) {
            return -1;
        } else {
            return this.nbSpawnAndCooldown.get(partialWaves)[1];
        }
    }

    public void setNbSpawnInWaves(int partialWaves, int nbSpawn) {
        if (nbSpawnAndCooldown.size() <= partialWaves) {
            System.out.printf("nbSpawn can't be set, because size is %d and was asked %d\n", nbSpawnAndCooldown.size(), partialWaves);
        } else {
            this.nbSpawnAndCooldown.get(partialWaves)[0] = nbSpawn;
        }
    }

    public void setCooldownInWaves(int partialWaves, int cooldown) {
        if (nbSpawnAndCooldown.size() <= partialWaves) {
            System.out.printf("cooldown can't be set, because size is %d and was asked %d\n", nbSpawnAndCooldown.size(), partialWaves);
        } else {
            this.nbSpawnAndCooldown.get(partialWaves)[1] = cooldown;
        }
    }

    public void addNbSpawnCooldownInWaves(int nbSpawn, int cooldown) {
        this.nbSpawnAndCooldown.add(new int[] {nbSpawn, cooldown});
    }

    public int getSpawn() {
        if (nbSpawnAndCooldown.size() <= this.getPartialWave()) {
            System.out.printf("nbSpawn can't be get, because size is %d and was asked %d\n", nbSpawnAndCooldown.size(), this.getPartialWave());
            return -1;
        } else {
            return this.nbSpawnAndCooldown.get(this.getPartialWave())[0];
        }
    }

    public int getCooldown() {
        if (nbSpawnAndCooldown.size() <= this.getPartialWave()) {
            System.out.printf("Cooldown can't be get, because size is %d and was asked %d\n", nbSpawnAndCooldown.size(), this.getPartialWave());
            return -1;
        } else {
            return this.nbSpawnAndCooldown.get(this.getPartialWave())[1];
        }
    }

    public void decreaseCooldwn() {
        if (nbSpawnAndCooldown.size() > this.getPartialWave()) {
            this.setCooldownInWaves(this.getPartialWave(), this.getCooldown()-1);
        }
    }

    public void increasePartialWaves() {
        this.partialWave = this.partialWave + 1;
    }

    public Hero spawnHero(int[] caseSpawn) {
        // faire spawn un hero et decrease le nombre a faire spawn
        // le cooldown sert a savoir si on peut spawn, il n'est pas gerer par wave
        if(this.getPartialWave() >= this.nbSpawnAndCooldown.size()) {
            return null:
        }
        if (this.getCooldownInWaves(this.getPartialWave()) <= 0 && this.getNbSpawInWaves(this.getPartialWave()) > 0) {
            // create heros and send them
            Random random = new Random();
            int nbToSpawn = this.getNbSpawInWaves(this.getPartialWave());
            int x = random.nextInt(Global.CaseHeight);
            int y = random.nextInt(Global.CaseWidth);
            Hero hero = (Hero) this.heros.get(this.partialWave).copy();
            hero.setPosition(new int[]{hero.getPosition()[0]+x, hero.getPosition()[1]+y});
            this.setNbSpawnInWaves(this.getPartialWave(), nbToSpawn-1);
            return hero;
        } else if (this.getCooldownInWaves(this.getPartialWave()) <= 0 && this.getNbSpawInWaves(this.getPartialWave()) == 0) {
            this.increasePartialWaves();
            return null;
        } else {
            return null;
        }
    }

}
