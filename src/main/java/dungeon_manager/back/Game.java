package main.java.dungeon_manager.back;

import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.shop.Shop;
import main.java.dungeon_manager.back.unit.Hero;

import java.util.ArrayList;

public class Game {
    // chef d'orchestre
    // possede : instance de map et plein d'autres (shop...), liste de posables (peut-etre pas) et liste de heros effectivement en jeu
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
    private int PV;
    private Mappy map;
    private Shop shop;
    private ArrayList<Posable> posables;
    private ArrayList<Hero> heroes;

    public Game() {
        this.PV = 20; //TODO reflechir si on le garde comme ca
        this.map = new Mappy();
        this.shop = new Shop();
        this.posables = new ArrayList<>();
        this.heroes = new ArrayList<>();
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

    public void setShop(Shop shop) {
        this.shop = shop;
    }

    public ArrayList<Posable> getPosables() {
        return posables;
    }

    public void setPosables(ArrayList<Posable> posables) {
        this.posables = posables;
    }

    public ArrayList<Hero> getHeroes(ArrayList<Hero> heroes) {
        return heroes;
    }

    public void setHeroes(ArrayList<Hero> heroes) {
        this.heroes = heroes;
    }
}
