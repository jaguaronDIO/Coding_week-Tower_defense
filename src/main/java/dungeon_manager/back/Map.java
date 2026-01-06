package main.java.dungeon_manager.back;

import main.java.dungeon_manager.back.posable.Posable;

public class Map {
    private Case[][] mappy;
    //Note mappy[0][0] est la case en haut à droite
    // [ (0,0) (1,0) ]
    // [ (0,1) (1,1) ]

    public Map(){
        mappy = new Case[32][32]; //Taille temporaire
        for(int i = 0; i < 32; i++){
            for(int j = 0; j < 32; j++){
                mappy[i][j] = new Case();
            }
        }
    }

    public Case getCase(int x, int y){
        return mappy[x][y];
    }

    public void setCase(int x, int y, Posable p){
        mappy[x][y].setPos(p);
    }

    public void setConstructible(int x, int y, boolean constructible){
        mappy[x][y].setConstructible(constructible);
    }

    public boolean isValid(){
        //Note : TODO avec les posable nécessaires : check s'il y a un chemin entre chaque spawner et au moins un objectif et check qu'il y ait au moins un chacun
        return true;
    }

    public boolean construct(int x, int y,Posable pos){
        if(mappy[x][y].construct(pos)){
            if(this.isValid()){
                return true;
            }
            mappy[x][y].setPos(null);
            return false;
        }
        return false;
    }

    public int deconstruct(int x, int y){
        return mappy[x][y].sell();
    }



}
