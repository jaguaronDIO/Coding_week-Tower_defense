package main.java.dungeon_manager.back;

import java.util.Arrays;

public class Session {
    private int level;
    private int[] stars;
    private boolean in_play;


    public Session() {
        this.level = 0;
        this.stars = new int[Global.NbLvl];
        Arrays.fill(this.stars, -1);
        //Note : un level débloqué a au moins 0 étoiles ; -1 signifie que le level[x] n'a pas été débloqué
        //Le nb maximum d'étoiles est de 3 pour l'instant seuls 5 levels sont considérées
        this.stars[0] = 0;
    }


    public void lvl_up () {
        this.level++;
        if(level < Global.NbLvl-1){
            this.stars[this.level] = 0;
        }
    }

    public void setLevel (int level) {
        this.level = level;
        for(int i = 0; i < Math.min(this.stars.length,level); i++) {
            this.stars[i] = Math.max(this.stars[i], 0);
        }
    }

    public int getLevel() {
        return this.level;
    }

    public int[] getStars() {
        return this.stars;
    }

    public void play(){
        this.in_play = true;
    }

    public void finish(int nb_star, int level){
        if(this.in_play){
            this.in_play = false;
            if(this.level >= 0 && level < this.stars.length-1){
                this.stars[level] = Math.max(nb_star, this.stars[level]);
                if(nb_star > 0 && level == this.level){
                    this.level++;
                    this.stars[this.level] = 0;
                }
            }

        }
    }




}
