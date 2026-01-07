package main.java.dungeon_manager.front;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.TerminalFactory;
import com.googlecode.lanterna.terminal.TerminalResizeListener;
import main.java.dungeon_manager.back.Global;
import main.java.dungeon_manager.back.Mappy;
import main.java.dungeon_manager.back.posable.Objective;
import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.SpikeTrap;
import main.java.dungeon_manager.back.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.back.unit.Corpo;

import java.io.IOException;
import java.util.Map;

public class Termi {

    public static void main(String[] args) {
        try {
            //Ici, on initialise tout ce qu'il faut pour le terminal

            TerminalSize size = new TerminalSize(Global.terminalWidth, Global.terminalHeight);

            Terminal terminal = new DefaultTerminalFactory().setInitialTerminalSize(size).createTerminal();
            terminal.enterPrivateMode();

            Screen screen = new TerminalScreen(terminal);
            screen.startScreen();
            screen.setCursorPosition(null);
            screen.doResizeIfNecessary();
            boolean keepRunning = true;

            //Et là on initialise un drawer, qui s'occupera de dessiner ce qu'il faut
            Drawer drawer = new Drawer();
            drawer.s = screen;

            //Ici, il faudrait initialiser le jeu
            int[] playerPosition = new int[]{Global.minLeft, Global.minTop};

            // init de tests...
            Wall wall = new Wall();
//            wall.setPosition(new int[]{1,3});

            Objective objective = new Objective("Waaaaaah");
            Objective spanw_ennemis = new Objective("Beuuuurk");

//            objective.setPosition(new int[]{2,9});

            MachineGunTurret machineGunTurret = new MachineGunTurret(1);
//            machineGunTurret.setPosition(new int[]{7,3});

            SpikeTrap spikeTrap = new SpikeTrap(1);
//            spikeTrap.setPosition(new int[]{10,10});

//            Corpo corpo = new Corpo("Bob", new int[]{9,9});

            Mappy mappy = new Mappy();
            mappy.construct(3, 5, wall.copy());
            mappy.construct(3, 6, wall.copy());
            mappy.construct(3, 7, wall.copy());
            mappy.construct(4, 7, wall.copy());
            mappy.construct(5, 7, wall.copy());
            mappy.construct(6, 7, machineGunTurret.copy());
            mappy.construct(4, 4, spikeTrap.copy());
            mappy.construct(4, 8, spikeTrap.copy());
            mappy.construct(5, 8, objective.copy());
            mappy.construct(5, 9, spanw_ennemis.copy());

            while (keepRunning) {

                KeyStroke keyStroke = screen.pollInput(); //Prends l'input

                if (keyStroke != null) { //S'il y en a : réalise l'action associée
                    if (keyStroke.getKeyType() == KeyType.Escape || keyStroke.getKeyType() == KeyType.EOF) {
                        keepRunning = false;
                    }

                    if (keyStroke.getKeyType() == KeyType.ArrowUp) {
                        playerPosition[1] = Math.max(Global.minTop, playerPosition[1] - Global.CaseHeight);
                    }
                    if (keyStroke.getKeyType() == KeyType.ArrowDown) {
                        playerPosition[1] = Math.min(Global.playingZoneWidth, playerPosition[1] + Global.CaseHeight);
                    }
                    if (keyStroke.getKeyType() == KeyType.ArrowLeft) {
                        playerPosition[0] = Math.max(Global.minLeft, playerPosition[0] - Global.CaseWidth);
                    }
                    if (keyStroke.getKeyType() == KeyType.ArrowRight) {
                        playerPosition[0] = Math.min(Global.playingZoneHeight, playerPosition[0] + Global.CaseWidth);
                    }
                }

                // Ici, il faut gérer le jeu, ses positions, etc

                screen.clear(); // Puis, on vide l'écran virtuel

                // Ensuite, l'on dessine
                //Game.accept(drawer)
//                wall.accept(drawer);
//                objective.accept(drawer);
//                machineGunTurret.accept(drawer);
//                spikeTrap.accept(drawer);
//                corpo.accept(drawer);

                for (int x=0; x<Global.mapNblines; x++){

                    for (int y=0; y<Global.mapNbCol; y++){
                        int x_term = x*Global.CaseWidth;
                        int y_term = y*Global.CaseHeight;
                        if (mappy.getCase(x, y).getPos() == null){
                            drawer.drawEmpty(x_term + Global.minLeft, y_term+Global.minTop);
                        } else {
                            mappy.getCase(x, y).getPos().accept(drawer);
                        }
                    }
                }

                drawer.drawUser(playerPosition[0], playerPosition[1]);

                screen.refresh();

                Thread.sleep(16);
            }

            screen.stopScreen(); // Fermeture propre

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
