package dungeon_manager.front;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import dungeon_manager.back.Game;
import dungeon_manager.back.Global;
import dungeon_manager.back.Waves;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.spawner.Spawner;
import dungeon_manager.back.posable.trap.Trap;
import dungeon_manager.back.posable.turret.Turret;
import dungeon_manager.back.shop.Shop;
import dungeon_manager.back.unit.Hero.Hero;
import dungeon_manager.back.unit.Monster.Monster;
import dungeon_manager.gameFactory.GameFactory;
import dungeon_manager.gameFactory.GameFactoryLevel1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class Termi {

    public static int[] userMoveMap(KeyStroke keyStroke, int[] playerPosition){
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
        return playerPosition;
    }

    public static int userMoveShop(KeyStroke keyStroke, int posShop, Game game, int[] selected){
        if (keyStroke.getKeyType() == KeyType.ArrowUp) {
            if (game.getMap().getCase(selected[0], selected[1]).getPos() != null){
                posShop = Math.max(0, posShop - game.getCaseShop(selected[0], selected[1], game.getMap().getCase(selected[0], selected[1]).getPos().getClass()).size()) ;
            } else {
                posShop = Math.max(0, posShop - game.getCaseShop(selected[0], selected[1]).size() - 1) ;
            }
        }
        if (keyStroke.getKeyType() == KeyType.ArrowDown) {
            if (game.getMap().getCase(selected[0], selected[1]).getPos() != null){
                posShop = Math.min(game.getCaseShop(selected[0], selected[1]).size() - 1, posShop + game.getCaseShop(selected[0], selected[1], game.getMap().getCase(selected[0], selected[1]).getPos().getClass()).size());
            } else {
                posShop = Math.min(game.getCaseShop(selected[0], selected[1]).size() - 1, posShop + game.getCaseShop(selected[0], selected[1]).size() - 1);
            }
        }
        if (keyStroke.getKeyType() == KeyType.ArrowLeft) {
            posShop = Math.max(0, posShop - 1);
        }
        if (keyStroke.getKeyType() == KeyType.ArrowRight) {
            posShop = Math.min(game.getCaseShop(selected[0], selected[1]).size() - 1, posShop + 1);
        }
        System.out.println(posShop);
        return posShop;
    }

    public static void initialyzePosCaseShop(ArrayList<Posable> caseShop) {
        int y_turret= Global.minTop;
        int y_wall = Global.minTop + Global.CaseHeight + Global.espaceShop;
        int y_trap = Global.minTop + Global.CaseHeight * 2 + Global.espaceShop * 2;
        int y_spawner = Global.minTop + Global.CaseHeight * 3 + Global.espaceShop * 3;
        for (Posable posable : caseShop ) {
            int x_trap = Global.playingZoneWidth + Global.minLeft*4;
            int x_turret = Global.playingZoneWidth + Global.minLeft*4;
            int x_wall = Global.playingZoneWidth + Global.minLeft*4;
            int x_spawner = Global.playingZoneWidth + Global.minLeft*4;
            if (posable instanceof Turret) {
                posable.setPosition(new int[]{x_turret, y_turret});
                x_turret += Global.CaseWidth + Global.espaceShop;
            } else if (posable instanceof Trap) {
                posable.setPosition(new int[]{x_trap, y_trap});
                x_trap += Global.CaseWidth + Global.espaceShop;
            } else if (posable instanceof Wall) {
                posable.setPosition(new int[]{x_wall, y_wall});
                x_wall += Global.CaseWidth + Global.espaceShop;
            } else if (posable instanceof Spawner) {
                posable.setPosition(new int[]{x_spawner,y_spawner});
            }
        }
    }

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
            boolean wave = false;
            boolean inShop = false;
            int[] selected = null;
            ArrayList<Posable> shopTemp = new ArrayList<>();
            int posShop = 0;

            //Et là on initialise un drawer, qui s'occupera de dessiner ce qu'il faut
            Drawer drawer = new Drawer();
            drawer.s = screen;

            //Ici, il faudrait initialiser le jeu
            int[] playerPosition = new int[]{Global.minLeft, Global.minTop};

            GameFactory gameFactory = new GameFactoryLevel1();
            Game game = gameFactory.createGame();

            while (keepRunning) {

                screen.clear(); // On vide l'écran virtuel

                if (game.hasWon()) {
                    drawer.drawMessageEnd(true);
                    screen.refresh();
                    Thread.sleep(3000);
                    break;
                }
                if (game.hasLost()) {
                    drawer.drawMessageEnd(false);
                    screen.refresh();
                    Thread.sleep(3000);
                    break;
                }

                KeyStroke keyStroke = screen.pollInput(); //Prends l'input

                if (keyStroke != null) { //S'il y en a : réalise l'action associée
                    if (keyStroke.getCharacter() != null) {
                        if (keyStroke.getCharacter().equals('w')) {
                            game.goToWave();
                        }
                        if (keyStroke.getCharacter().equals('s')) {
                            inShop = !inShop;
                            posShop = 0;
                            selected = new int[]{playerPosition[1] / Global.CaseWidth - 1, playerPosition[0] / Global.CaseHeight - 1};
                            shopTemp = game.getShop().getCaseShop(selected[0], selected[1]);
                            initialyzePosCaseShop(shopTemp);
                        }
                    }
                    if (keyStroke.getKeyType() == KeyType.Escape || keyStroke.getKeyType() == KeyType.EOF) {
                        keepRunning = false;
                    } else if (keyStroke.getKeyType() == KeyType.Backspace && inShop){
                        game.Sell(selected[0], selected[1]);
                        initialyzePosCaseShop(shopTemp);
                    } else if (keyStroke.getKeyType() == KeyType.Enter) {
                        if (inShop) {
                            game.Purchase(selected[0], selected[1], shopTemp.get(posShop));
                            inShop = false;
                        } else {
                            inShop = true;
                            posShop = 0;
                            selected = new int[]{playerPosition[1] / Global.CaseWidth - 1, playerPosition[0] / Global.CaseHeight - 1};
                            shopTemp = game.getShop().getCaseShop(selected[0], selected[1]);
                            initialyzePosCaseShop(shopTemp);
                        }
                    } else {
                        if (inShop) {
                            posShop = userMoveShop(keyStroke, posShop, game, selected);

                        } else {
                            userMoveMap(keyStroke, playerPosition);
                        }
                    }
                }

                game.update();

                if (inShop) {
                    for (Posable p : shopTemp) {
                        p.accept(drawer);
                        int TitletextPos_x = p.getPosition()[0] - Global.CaseWidth*2;
                        int TitletextPos_y = p.getPosition()[1] - Global.CaseHeight/2;
                        int moneyPos_x = TitletextPos_x + p.getName().length() + 2;
                        if (shopTemp != null) {
                            drawer.drawCosts(p.getValue(), moneyPos_x, TitletextPos_y, game.getShop().checkMoney(p.getValue()));
                            drawer.drawCategoryTitle(p.getName(), TitletextPos_x, TitletextPos_y);
                        }
                    }

                }

                // Ici, il faut gérer le jeu, ses positions, etc

                // Ensuite, l'on dessine
                //Game.accept(drawer)
//                wall.accept(drawer);
//                objective.accept(drawer);
//                machineGunTurret.accept(drawer);
//                spikeTrap.accept(drawer);
//                corpo.accept(drawer);

                for (int x = 0; x < Global.mapNblines; x++) {

                    for (int y = 0; y < Global.mapNbCol; y++) {
                        int x_term = x * Global.CaseWidth;
                        int y_term = y * Global.CaseHeight;
                        if (game.getMap().getCase(x, y).getPos() == null) {
                            drawer.drawEmpty(x_term + Global.minLeft, y_term + Global.minTop);
                        } else {
                            game.getMap().getCase(x, y).getPos().accept(drawer);
                        }
                    }
                }


                for (Hero hero : game.getHeroes()) {
                    hero.accept(drawer);
                }
                for (Monster monster : game.getMonsters()) {
                    monster.accept(drawer);
                }

                drawer.drawUser(playerPosition[0], playerPosition[1]);
                if (inShop && !shopTemp.isEmpty()){
                    drawer.drawUser(shopTemp.get(posShop).getPosition()[0], shopTemp.get(posShop).getPosition()[1]);
                }
                drawer.drawUserMoney(game.getShop().getMoney());
                drawer.drawHealth(game.getPV(), Global.MaxHealth);
                drawer.drawControls();

                screen.refresh();

                Thread.sleep(16);
            }

            screen.stopScreen(); // Fermeture propre

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}


