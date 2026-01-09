package dungeon_manager.back;

import dungeon_manager.gameFactory.GameFactory;
import dungeon_manager.gameFactory.GameFactoryLevel1;
import dungeon_manager.gameFactory.GameFactoryLevel2;
import dungeon_manager.gameFactory.GameFactoryLevel3;

import java.util.Arrays;

public class Session implements java.io.Serializable{
    private int level;
    private int currentLevel;
    private int[] stars;
    private boolean in_play;


    public Session() {
        this.currentLevel = 0;
        this.level = 0;
        this.stars = new int[Global.NbLvl];
        Arrays.fill(this.stars, -1);
        //Note : un level débloqué a au moins 0 étoiles ; -1 signifie que le level[x] n'a pas été débloqué
        //Le nb maximum d'étoiles est de 3 pour l'instant seuls 5 levels sont considérées
        this.stars[0] = 0;
    }

    public boolean isInPlay() {
        return in_play;
    }

    public void incrementCurrentLevel() {
        if((this.currentLevel == this.level)) {
            this.currentLevel = 0;
        }else{
            this.currentLevel++;

        }
    }

    public void decreaseCurrentLevel() {
        if((this.currentLevel == 0)) {
            this.currentLevel = this.level;
        }else{
            this.currentLevel--;

        }
    }

    public void setCurrentLevel(int level) {
        this.currentLevel = level;
    }

    public int getCurrentLevel() {
        return currentLevel;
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

    public int getCurrentStar() {
        return this.stars[this.currentLevel];
    }

    public void play(){
        this.in_play = true;
    }

    public void finish(Game game){
        int nb_star = game.getStar();
        if(this.in_play){
            this.in_play = false;
            if(this.level >= 0 && currentLevel < this.stars.length-1){
                this.stars[currentLevel] = Math.max(nb_star, this.stars[currentLevel]);
                if(nb_star > 0 && currentLevel == this.level){
                    this.level++;
                    this.stars[this.level] = 0;
                }
            }

        }
    }


    public Game createGame(){
        GameFactory gameFactory;
        Game game;
        switch(this.currentLevel){
            case 0:
                gameFactory = new GameFactoryLevel1();
                break;
            case 1 :
                gameFactory = new GameFactoryLevel2();
                break;
            case 2 :
                gameFactory = new GameFactoryLevel3();
                break;

            default:
                gameFactory = new GameFactoryLevel1();

        }
        game = gameFactory.createGame();
        this.in_play = true;
        return game;
    }





}
