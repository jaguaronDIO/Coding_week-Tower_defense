package main.java.dungeon_manager.front;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.Screen;
import main.java.dungeon_manager.back.Posable;

public class Drawer {

    public void draw(Screen s, int i, int j,Posable p) {
        s.setCharacter(i, j, new TextCharacter(' '));

    }

    //Note : Objectif : faire de la surcharge pour ne jamais utilisé qu'une seule méthode draw, qui draw ce qu'on veut.
    //public void draw(Screen s, int i, int j, Hero h)


}
