package main.java.dungeon_manager.back;

import main.java.dungeon_manager.back.unit.Corpo;
import main.java.dungeon_manager.back.unit.Hero;

import java.util.ArrayList;
import java.util.Random;

public class Waves {
    public ArrayList<Hero> heros;
    public ArrayList<int[]> nb_spawn_and_time;

    public Waves() {
        heros = new ArrayList<>();
        nb_spawn_and_time = new ArrayList<>();
    }

    public void setHeros(ArrayList<Hero> heros) {
        this.heros = heros;
    }

    public ArrayList<Hero> getHeros() {
        return heros;
    }

    public ArrayList<int[]> getNb_spawn_and_time() {
        return nb_spawn_and_time;
    }

    public void setNb_spawn_and_time(ArrayList<int[]> nb_spawn_and_time) {
        this.nb_spawn_and_time = nb_spawn_and_time;
    }

    public void manageWave() {
        int length = heros.size();
        Random random = new Random();
        for (int i = 0; i < length; i=i+1) {
            int nb_spawn = nb_spawn_and_time.get(i)[0];
            int time = nb_spawn_and_time.get(i)[1];

            int x = random.nextInt(5);
            int y = random.nextInt(5);
            Corpo corpo = new Corpo("Bob", new int[]{x,y}); //TODO rajouter les coordonnes de la case
            for (int k=0; k<nb_spawn; k=k+1) {
                //corpo.copy
                // new corpo a de nouveau x et y
                // voir pour l'ajout de map
            }

            // voir comment gerer le time -> pas de possibilite de tout arreter (le reste doit tourner)
            // -> faire un envoi, qui passe ensuite dans un game manager qui time tout
        }
    }
}
