package dungeon_manager.front;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.screen.Screen;
import dungeon_manager.back.Global;
import dungeon_manager.back.posable.Objective;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.spawner.Spawner;
import dungeon_manager.back.posable.trap.SpikeTrap;
import dungeon_manager.back.posable.turret.MachineGunTurret;
import dungeon_manager.back.unit.Hero.Corpo;
import dungeon_manager.back.unit.Monster.Sbire;

import java.io.IOException;

public class Drawer implements DrawerVisitor{

    public Screen s;

    //Note : Objectif : faire de la surcharge pour ne jamais utilisé qu'une seule méthode draw, qui draw ce qu'on veut.

    /* TODO
    - DONE reflechir a comment faire les fonctions pour dessiner les instances precises (ex : posable.piege.pic doit etre dessine differement de posable.mur)
    - DONE faire le code precis dans les cas donnes (mur, heros, null, tourelle, entree, objectif) 5*5
    murs (###, ###, ###), tourelle (###, #@#, ###), entree (~~~, ( ), ~~~), objectif ($$$, $$$, $$$), heros (*)
    - les cases sont en x par x, faire attention aux differentes tailles d'objets, pas a cheval sur les cases
    - possibilite de preselection de pose, mis de couleur differente
    - clignotage quand personnages blesses
    - truc qui appelle les drawers sur les differentes classes
     */

    /* en cours de pensees
    - utilisation du pattern Visitor :
        - DONE  rajout de la méthode accept(v:Visitor) à Posable
        - DONE rajouter les details quand accept pour chaque sous-classe (detail du dessin) dans Drawer
        - DONE creer l'interface Visitor, qui a acces a Posable, aux Mobs et aux Visitors concrets
        - DONE creer les Visitors concrets (Drawer deja creer), qui appellent visit() et qui connait le client Termi
        - Posable connait Termi ? Non, surtout pas !
     */

    //public void draw(Screen s, int i, int j, Hero h)

    @Override
    public void drawUser(int i, int j) throws IOException {
        for (int k=0; k<5; k=k+1) {
            for (int l=0; l<5; l=l+1) {
                TextCharacter c = s.getBackCharacter(i+k, j+l).withForegroundColor(TextColor.ANSI.MAGENTA).withBackgroundColor(TextColor.ANSI.WHITE_BRIGHT);
                s.newTextGraphics().setCharacter(i+k, j+l, c);
            }
        }
    }

    @Override
    public void drawEmpty(int i, int j) {
        for (int k=0; k<5; k=k+1) {
            for (int l=0; l<5; l=l+1) {
                s.setCharacter(j+k, i+l, new TextCharacter('.'));
            }
        }
    }

    @Override
    public void drawMoney(int value, int x, int y, boolean accepted){
        String str = String.valueOf(value);
        int pos = 0;
        for (Character c : str.toCharArray()) {
            if (accepted) {
                s.setCharacter(y +pos, x, new TextCharacter(c).withForegroundColor(TextColor.ANSI.GREEN));
            } else {
                s.setCharacter(y +pos, x, new TextCharacter(c).withForegroundColor(TextColor.ANSI.RED));
            }
        }
    }

    @Override
    public void drawCorpo(Corpo corpo, int i, int j) {
        // corpo is C
        s.setCharacter(j, i, new TextCharacter('C'));
    }

    @Override
    public void drawWall(Wall wall, int i, int j) {
        for (int k=0; k<5; k=k+1) {
            for (int l=0; l<5; l=l+1) {
                s.setCharacter(i+k, j+l, new TextCharacter('#'));
            }
        }
    }

    @Override
    public void drawSpikeTrap(SpikeTrap spikeTrap, int i, int j) {
        // spike is *
        for (int k=0; k<5; k=k+1) {
            for (int l=0; l<5; l=l+1) {
                s.setCharacter(i+k, j+l, new TextCharacter('*'));
            }
        }
    }
    @Override
    public void drawSpawner(Spawner spawner, int i, int j){
        for (int k=0; k<5; k=k+1) {
            for (int l=0; l<5; l=l+1) {
                s.setCharacter(i+k, j+l, new TextCharacter('o'));
            }
        }
    }


    @Override
    public void drawMachineGunTurret(MachineGunTurret machineGunTurret, int i, int j) {
        // machine gun turret is
        /*
        #####
        #@@@#
        #@@@#
        #@@@#
        #####
         */
        for (int k=0; k<5; k=k+1) {
            for (int l=0; l<5; l=l+1) {
                s.setCharacter(i+k, j+l, new TextCharacter('#'));
            }
        }

        for (int k=0; k<3; k=k+1) {
            for (int l=0; l<3; l=l+1) {
                s.setCharacter(i+k+1, j+l+1, new TextCharacter('@'));
            }
        }
        s.setCharacter(i+2, j+2, new TextCharacter('@'));

    }

    @Override
    public void drawObjective(Objective objective, int i, int j) {
        for (int k=0; k<5; k=k+1) {
            for (int l=0; l<5; l=l+1) {
                s.setCharacter(j * Global.CaseWidth + k + Global.minLeft, i * Global.CaseHeight + l + Global.minTop, new TextCharacter('$'));
            }
        }

    }

    @Override
    public void drawSbire(Sbire sbire, int i, int j){
        s.setCharacter(j, i, new TextCharacter('S'));
    }


    /*
    @Override
    public void drawGame(Game game){
        //map, liste hero, liste de posables
        for (Posable posable:la liste de posables) {
            posable.accept(this)
        }

        for (Hero hero, liste de heros) {
            hero.accept()
        }
    }
     */
}
