package dungeon_manager.front;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import dungeon_manager.back.Global;
import dungeon_manager.back.posable.Objective;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.trap.Caltrop;
import dungeon_manager.back.posable.trap.Landmine;
import dungeon_manager.back.posable.trap.SpikeTrap;
import dungeon_manager.back.posable.turret.*;
import dungeon_manager.back.unit.Hero.Corpo;
import dungeon_manager.back.unit.Hero.Merc;
import dungeon_manager.back.unit.Hero.Stan;
import dungeon_manager.back.unit.Monster.Sbire;
import dungeon_manager.back.posable.spawner.Spawner;
import dungeon_manager.back.unit.Monster.Stagiaires;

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
        TextGraphics graphics = s.newTextGraphics();
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                TextCharacter c = s.getBackCharacter(i + k, j + l).withForegroundColor(TextColor.ANSI.MAGENTA).withBackgroundColor(TextColor.ANSI.WHITE_BRIGHT);
                graphics.setCharacter(i + k, j + l, c);
            }
        }
    }

    @Override
    public void drawEmpty(int i, int j) {
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(j + k, i + l, new TextCharacter('.'));
            }
        }
    }

    @Override
    public void drawCase(int i, int j) throws IOException {
        TextGraphics graphics = s.newTextGraphics();
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                TextCharacter c = s.getBackCharacter(i + k, j + l).withForegroundColor(TextColor.ANSI.RED);
                graphics.setCharacter(i + k, j + l, c);
            }
        }
    }

    @Override
    public void drawShop() {
        String str = "Shop";
        int pos = 0;
        for (Character c : str.toCharArray()) {
            s.setCharacter(Global.playingZoneWidth + pos + Global.minLeft, Global.espaceShop, new TextCharacter(c).withForegroundColor(TextColor.ANSI.YELLOW_BRIGHT));
            pos += 1;
        }
    }

    @Override
    public void drawCosts(int value, int x, int y, boolean accepted){
        String str = String.valueOf(value);
        int pos = 0;
        for (Character c : str.toCharArray()) {
            if (accepted) {
                s.setCharacter(x + pos, y, new TextCharacter(c).withForegroundColor(TextColor.ANSI.GREEN));
            } else {
                s.setCharacter(x + pos, y, new TextCharacter(c).withForegroundColor(TextColor.ANSI.RED));
            }
            pos += 1;
        }
    }

    @Override
    public void drawUpgrade(int value){
        String str = "Upgrade :" + value;
        int pos = 0;
        for (Character c : str.toCharArray()) {
            s.setCharacter( Global.playingZoneWidth + Global.minLeft*2 + pos , Global.playingZoneHeight + 2, new TextCharacter(c).withForegroundColor(TextColor.ANSI.YELLOW));
            pos += 1;
        }

    }

    @Override
    public void drawCategoryTitle(String title, int x, int y) {
        int pos = 0;
        for (Character c : title.toCharArray()) {
            s.setCharacter(x + pos, y, new TextCharacter(c).withForegroundColor(TextColor.ANSI.WHITE_BRIGHT));
            pos += 1;
        }
    }

    @Override
    public void drawCorpo(Corpo corpo, int i, int j) {
        // corpo is C
        s.setCharacter(i, j, new TextCharacter('C').withForegroundColor(TextColor.ANSI.BLACK).withBackgroundColor(TextColor.ANSI.BLUE_BRIGHT));
    }

    @Override
    public void drawMerc(Merc merc, int i, int j) {
        // corpo is C
        s.setCharacter(i, j, new TextCharacter('M').withForegroundColor(TextColor.ANSI.BLACK).withBackgroundColor(TextColor.ANSI.BLUE_BRIGHT));
    }

    public void drawStan(Stan stan, int i, int j) {
        // corpo is C
        s.setCharacter(i, j, new TextCharacter('B').withForegroundColor(TextColor.ANSI.BLACK).withBackgroundColor(TextColor.ANSI.BLUE_BRIGHT));
    }

    @Override
    public void drawWall(Wall wall, int i, int j) {
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('#'));
            }
        }
    }

    @Override
    public void drawSpikeTrap(SpikeTrap spikeTrap, int i, int j) {
        // spike is *
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('*'));
            }
        }
    }
    @Override
    public void drawLandmine(Landmine landmine, int i, int j) {
        // spike is *
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('0'));
            }
        }
    }

    @Override
    public void drawCaltrop(Caltrop caltrop, int i, int j) {
        // caltrop is ¤
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('¤'));
            }
        }
    }


    @Override
    public void drawSpawner(Spawner spawner, int i, int j) {
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('o'));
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
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('#'));
            }
        }

        for (int k = 0; k < 3; k = k + 1) {
            for (int l = 0; l < 3; l = l + 1) {
                s.setCharacter(i + k + 1, j + l + 1, new TextCharacter('@'));
            }
        }

    }

    @Override
    public void drawRocketTurret(RocketTurret rocketTurret, int i, int j) {
        // machine gun turret is
        /*
        #####
        #@$@#
        #$$$#
        #@$@#
        #####
         */
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('#'));
            }
        }

        for (int k = 0; k < 3; k = k + 1) {
            for (int l = 0; l < 3; l = l + 1) {
                s.setCharacter(i + k + 1, j + l + 1, new TextCharacter('$'));
            }
        }
        s.setCharacter(i + 1, j + 1, new TextCharacter('@'));
        s.setCharacter(i + 3, j + 3, new TextCharacter('@'));
        s.setCharacter(i + 1, j + 3, new TextCharacter('@'));
        s.setCharacter(i + 3, j + 1, new TextCharacter('@'));


    }

    @Override
    public void drawLeftBaseTurret(LeftBaseTurret turret, int i, int j) {
        // machine gun turret is
        /*
        #####
        <####
        <####
        <####
        #####
         */
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('#'));
            }
        }

        for (int k = 0; k < 3; k = k + 1) {
                s.setCharacter(i , j + k + 1, new TextCharacter('<'));
        }

    }

    @Override
    public void drawUpBaseTurret(UpBaseTurret turret, int i, int j) {
        // machine gun turret is
        /*
        #^^^#
        #####
        #####
        #####
        #####
         */
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('#'));
            }
        }

        for (int k = 0; k < 3; k = k + 1) {
            s.setCharacter(i + k + 1 , j , new TextCharacter('^'));
        }

    }
    @Override
    public void drawDownBaseTurret(DownBaseTurret turret, int i, int j) {
        // machine gun turret is
        /*
        #####
        #####
        #####
        #####
        #vvv#
         */
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('#'));
            }
        }

        for (int k = 0; k < 3; k = k + 1) {
            s.setCharacter(i + k + 1 , j + 4 , new TextCharacter('v'));
        }

    }


    @Override
    public void drawRightBaseTurret(RightBaseTurret turret, int i, int j) {
        // machine gun turret is
        /*
        #####
        ####>
        ####>
        ####>
        #####
         */
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                s.setCharacter(i + k, j + l, new TextCharacter('#'));
            }
        }

        for (int k = 0; k < 3; k = k + 1) {
            s.setCharacter(i + 4 , j + k + 1, new TextCharacter('>'));
        }

    }

    @Override
    public void drawObjective(Objective objective, int i, int j) {
        for (int k = 0; k < 5; k = k + 1) {
            for (int l = 0; l < 5; l = l + 1) {
                if (objective.getType().equals("OldTech")) {
                    s.setCharacter(j * Global.CaseWidth + k + Global.minLeft, i * Global.CaseHeight + l + Global.minTop, new TextCharacter('$').withForegroundColor(TextColor.ANSI.GREEN_BRIGHT));
                } else {
                    s.setCharacter(j * Global.CaseWidth + k + Global.minLeft, i * Global.CaseHeight + l + Global.minTop, new TextCharacter('$').withForegroundColor(TextColor.ANSI.RED_BRIGHT));
                }
            }
        }

    }

    @Override
    public void drawSbire(Sbire sbire, int i, int j) {
        s.setCharacter(i, j, new TextCharacter('S').withForegroundColor(TextColor.ANSI.WHITE_BRIGHT).withBackgroundColor(TextColor.ANSI.RED_BRIGHT));
    }

    @Override
    public void drawStagiaires(Stagiaires stagiaire, int i, int j) {
        s.setCharacter(i, j, new TextCharacter('W').withForegroundColor(TextColor.ANSI.WHITE_BRIGHT).withBackgroundColor(TextColor.ANSI.RED_BRIGHT));
    }




    @Override
    public void drawHealth(int currentHealth, int maxHealth){
        String str = "Health: " + currentHealth + " /" + maxHealth;
        int pos = 0;
        for (Character c : str.toCharArray()) {
            s.setCharacter(Global.playingZoneWidth + Global.minLeft*2 + pos , Global.playingZoneHeight - 2, new TextCharacter(c).withForegroundColor(TextColor.ANSI.GREEN_BRIGHT));
            pos += 1;
        }

    }

    @Override
    public void drawMode(Boolean inBattle){
        String str;
        int pos = 0;
        if(inBattle){
            str = "Battle !";
            for (Character c : str.toCharArray()) {
                s.setCharacter(Global.playingZoneWidth + Global.minLeft*2 + pos , Global.playingZoneHeight - 3, new TextCharacter(c).withForegroundColor(TextColor.ANSI.RED_BRIGHT));
                pos += 1;
            }
        } else {
            str = "Build !";
            for (Character c : str.toCharArray()) {
                s.setCharacter(Global.playingZoneWidth + Global.minLeft*2 + pos , Global.playingZoneHeight - 3, new TextCharacter(c).withForegroundColor(TextColor.ANSI.BLUE_BRIGHT));
                pos += 1;
            }
        }


    }

    @Override
    public void drawMessageEnd(boolean win) {
        int pos = 0;
        if (win) {
            for (char c : Global.messageWin.toCharArray()) {
                s.setCharacter(Global.playingZoneWidth / 2 + pos, Global.playingZoneHeight / 2, new TextCharacter(c).withForegroundColor(TextColor.ANSI.GREEN_BRIGHT));
                pos += 1;
            }
        } else {
            for (char c : Global.messageLose.toCharArray()) {
                s.setCharacter(Global.playingZoneWidth / 2 + pos, Global.playingZoneHeight / 2, new TextCharacter(c).withForegroundColor(TextColor.ANSI.RED_BRIGHT));
                pos += 1;
            }
        }
    }

    @Override
    public void drawUserMoney(int value){

        String str = "Money: " + value + " EuroDollars";
        int pos = 0;
        for (Character c : str.toCharArray()) {
            s.setCharacter(Global.playingZoneWidth + Global.minLeft*2 + pos , Global.playingZoneHeight - 1, new TextCharacter(c).withForegroundColor(TextColor.ANSI.YELLOW_BRIGHT));
            pos += 1;
        }
    }

    @Override
    public void drawControls(){
        int pos = 0;
        for (Character c : Global.Controls.toCharArray()) {
            s.setCharacter(Global.minLeft*2 + pos , Global.playingZoneHeight + Global.minTop + 2, new TextCharacter(c).withForegroundColor(TextColor.ANSI.WHITE_BRIGHT));
            pos += 1;
        }
    }


}
