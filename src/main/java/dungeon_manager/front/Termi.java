package main.java.dungeon_manager.front;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import main.java.dungeon_manager.back.posable.Objective;
import main.java.dungeon_manager.back.posable.Wall;
import main.java.dungeon_manager.back.posable.trap.SpikeTrap;
import main.java.dungeon_manager.back.posable.turret.MachineGunTurret;
import main.java.dungeon_manager.back.unit.Corpo;

import java.io.IOException;

public class Termi {

    public static void main(String[] args) {
        try {
            //Ici, on initialise tout ce qu'il faut pour le terminal
            Terminal terminal = new DefaultTerminalFactory().createTerminal();
            terminal.enterPrivateMode();
            Screen screen = new TerminalScreen(terminal);
            screen.startScreen();
            screen.setCursorPosition(null);
            boolean keepRunning = true;

            //Et là on initialise un drawer, qui s'occupera de dessiner ce qu'il faut
            Drawer drawer = new Drawer();
            drawer.s = screen;

            //Ici, il faudrait initialiser le jeu

            // init de tests...
            Wall wall = new Wall();
            wall.setPosition(new int[]{1,3});

            Objective objective = new Objective("Waaaaaah");
            objective.setPosition(new int[]{2,9});

            MachineGunTurret machineGunTurret = new MachineGunTurret(1);
            machineGunTurret.setPosition(new int[]{7,3});

            SpikeTrap spikeTrap = new SpikeTrap(1);
            spikeTrap.setPosition(new int[]{10,10});

            Corpo corpo = new Corpo("Bob", new int[]{9,9});

            while (keepRunning) {

                KeyStroke keyStroke = screen.pollInput(); //Prends l'input

                if (keyStroke != null) { //S'il y en a : réalise l'action associée
                    if (keyStroke.getKeyType() == KeyType.Escape || keyStroke.getKeyType() == KeyType.EOF) {
                        keepRunning = false;
                    }

                    if (keyStroke.getKeyType() == KeyType.ArrowUp) ;
                    if (keyStroke.getKeyType() == KeyType.ArrowDown) ;
                    if (keyStroke.getKeyType() == KeyType.ArrowLeft) ;
                    if (keyStroke.getKeyType() == KeyType.ArrowRight) ;
                }

                // Ici, il faut gérer le jeu, ses positions, etc



                screen.clear(); // Puis, on vide l'écran virtuel

                // Ensuite, l'on dessine
                //Game.accept(drawer)
                wall.accept(drawer);
                objective.accept(drawer);
                machineGunTurret.accept(drawer);
                spikeTrap.accept(drawer);
                corpo.accept(drawer);



                screen.refresh();

                Thread.sleep(16);
            }

            screen.stopScreen(); // Fermeture propre

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
