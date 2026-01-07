package main.java.dungeon_manager.front;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import main.java.dungeon_manager.back.Game;
import main.java.dungeon_manager.back.Global;
import main.java.dungeon_manager.back.posable.Objective;

import java.io.IOException;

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

            Game game = new Game();

            game.getMap().setOldTech(5, 9);
            game.getMap().setEntrance(0, 0);

            game.getCombatManager().setObjective(game.getMap().getOldTech());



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
                        playerPosition[1] = Math.min(Global.playingZoneHeight, playerPosition[1] + Global.CaseHeight);
                    }
                    if (keyStroke.getKeyType() == KeyType.ArrowLeft) {
                        playerPosition[0] = Math.max(Global.minLeft, playerPosition[0] - Global.CaseWidth);
                    }
                    if (keyStroke.getKeyType() == KeyType.ArrowRight) {
                        playerPosition[0] = Math.min(Global.playingZoneWidth, playerPosition[0] + Global.CaseWidth);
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
                        if (game.getMap().getCase(x, y).getPos() == null){
                            drawer.drawEmpty(y_term + Global.minLeft, x_term+Global.minTop);
                        } else {
                            game.getMap().getCase(x, y).getPos().accept(drawer);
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
