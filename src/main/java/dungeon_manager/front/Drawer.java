package main.java.dungeon_manager.front;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.Screen;
import main.java.dungeon_manager.back.Posable;

public class Drawer {

    public void draw(Screen s, int i, int j,Posable p) {
        s.setCharacter(i, j, new TextCharacter(' '));

    }

    //Note : Objectif : faire de la surcharge pour ne jamais utilisé qu'une seule méthode draw, qui draw ce qu'on veut.

    /* TODO
    - reflechir a comment faire les fonctions pour dessiner les instances precises (ex : posable.piege.pic doit etre dessine differement de posable.mur)
    - faire le code precis dans les cas donnes (mur, heros, null, tourelle, entree, objectif) 5*5
    murs (###, ###, ###), tourelle (###, #@#, ###), entree (~~~, ( ), ~~~), objectif ($$$, $$$, $$$), heros (*)
    - les cases sont en x par x, faire attention aux differentes tailles d'objets, pas a cheval sur les cases
    - possibilite de preselection de pose, mis de couleur differente
    - clignotage quand personnages blesses
    - truc qui appelle les drawers sur les differentes classes
     */

    /* en cours de pensees
    - utilisation du pattern Visitor :
        - rajout de la méthode accept(v:Visitor) à Posable
        - rajouter les details quand accept pour chaque sous-classe (detail du dessin) dans Visitor (Drawer)
        - creer l'interface Visitor, qui a acces a Posable, aux Mobs et aux Visitors concrets
        - creer les Visitors concrets (Drawer deja creer), qui appellent visit() et qui connait le client Termi
        - Posable connait Termi ? Non, surtout pas !
     */

    //public void draw(Screen s, int i, int j, Hero h)


}
