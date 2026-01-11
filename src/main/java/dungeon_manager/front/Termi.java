package dungeon_manager.front;
import java.io.IOException;
import java.util.ArrayList;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import dungeon_manager.back.Game;
import dungeon_manager.back.Global;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.spawner.Spawner;
import dungeon_manager.back.posable.trap.Trap;
import dungeon_manager.back.posable.turret.Turret;
import dungeon_manager.back.unit.Hero.Hero;
import dungeon_manager.back.unit.Monster.Monster;
import dungeon_manager.gameFactory.GameFactory;
import dungeon_manager.gameFactory.GameFactoryLevelAll;

public class Termi {

    public static void userMoveMap(KeyStroke keyStroke, int[] playerPosition){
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

    public static int userMoveShop(KeyStroke keyStroke, int posShop, Game game, int[] selected){
        if (keyStroke.getKeyType() == KeyType.ArrowUp) {
            if (game.getMap().getCase(selected[0], selected[1]).getPos() != null){
                posShop = Math.max(0, posShop - game.getShoppy(selected[0], selected[1]).size()) ;
            } else {
                posShop = Math.max(0, posShop - game.getShoppy(selected[0], selected[1]).size() - 1) ;
            }
        }
        if (keyStroke.getKeyType() == KeyType.ArrowDown) {
            if (game.getMap().getCase(selected[0], selected[1]).getPos() != null){
                posShop = Math.min(game.getShoppy(selected[0], selected[1]).size() - 1, posShop + game.getShoppy(selected[0], selected[1]).size());
            } else {
                posShop = Math.min(game.getShoppy(selected[0], selected[1]).size() - 1, posShop + game.getShoppy(selected[0], selected[1]).size() - 1);
            }
        }
        if (keyStroke.getKeyType() == KeyType.ArrowLeft) {
            posShop = Math.max(0, posShop - 1);
        }
        if (keyStroke.getKeyType() == KeyType.ArrowRight) {
            posShop = Math.min(game.getShoppy(selected[0], selected[1]).size() - 1, posShop + 1);
        }
        return posShop;
    }

    public static void initialyzePosCaseShop(ArrayList<Posable> caseShop) {
        int y_turret= Global.mapNbCol + 2;
        int y_wall = Global.mapNbCol + 2;
        int y_trap = Global.mapNbCol + 2;
        int y_spawner = Global.mapNbCol + 2;
        for (Posable posable : caseShop ) {
            int x_trap = 4;
            int x_turret = 0;
            int x_wall = 2;
            int x_spawner = 6;
            if (posable instanceof Turret) {
                posable.setPosition(new int[]{x_turret, y_turret});
                y_turret += 3;
            } else if (posable instanceof Trap) {
                posable.setPosition(new int[]{x_trap, y_trap});
                y_trap += 3;
            } else if (posable instanceof Wall) {
                posable.setPosition(new int[]{x_wall, y_wall});
                y_wall += 3;
            } else if (posable instanceof Spawner) {
                posable.setPosition(new int[]{x_spawner,y_spawner});
                y_spawner += 3;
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
            int gameSpeed = 16;

            //Et là on initialise un drawer, qui s'occupera de dessiner ce qu'il faut
            Drawer drawer = new Drawer();
            drawer.s = screen;

            //Ici, il faudrait initialiser le jeu
            int[] playerPosition = new int[]{Global.minLeft, Global.minTop};

            GameFactory gameFactory = new GameFactoryLevelAll();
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
                            shopTemp = game.getShoppy(selected[0], selected[1]);
                            initialyzePosCaseShop(shopTemp);
                        }
                        if (keyStroke.getCharacter().equals('+')) {
                            gameSpeed = Math.max(1, gameSpeed - 1);
                        }
                        if (keyStroke.getCharacter().equals('-')){
                            gameSpeed = Math.min(16, gameSpeed + 1);
                        }
                        if (keyStroke.getCharacter().equals(' ') && inShop){
                            game.upgrade(selected[0], selected[1]);
                        }
                    }
                    if (keyStroke.getKeyType() == KeyType.Escape || keyStroke.getKeyType() == KeyType.EOF) {
                        keepRunning = false;
                    } else if (keyStroke.getKeyType() == KeyType.Backspace && inShop){
                        game.Sell(selected[0], selected[1]);
                        initialyzePosCaseShop(shopTemp);
                    } else if (keyStroke.getKeyType() == KeyType.Enter) {
                        if (inShop) {
                            if (!shopTemp.isEmpty()) {
                                game.Purchase(selected[0], selected[1], shopTemp.get(posShop));
                            }
                            inShop = false;
                        } else {
                            inShop = true;
                            posShop = 0;
                            selected = new int[]{playerPosition[1] / Global.CaseWidth - 1, playerPosition[0] / Global.CaseHeight - 1};
                            shopTemp = game.getShoppy(selected[0], selected[1]);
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
                    drawer.drawShop();
                    if (game.getMap().getCase(selected[0], selected[1]).getPos() != null && game.getMap().getCase(selected[0], selected[1]).getPos().getLevel() < game.getMap().getCase(selected[0], selected[1]).getPos().getMaxLevel()  ) {
                        drawer.drawUpgrade(game.getMap().getCase(selected[0], selected[1]).getPos().getValue());
                    }
                    for (Posable p : shopTemp) {
                        p.accept(drawer);
                        int TitletextPos_x = p.getPosition()[1]*Global.CaseWidth + Global.CaseWidth/2;
                        int TitletextPos_y = p.getPosition()[0]*Global.CaseHeight + Global.CaseHeight/2;
                        int moneyPos_x = TitletextPos_x + p.getName().length()/2;
                        int moneyPos_y = TitletextPos_y + 1;
                        if (shopTemp != null) {
                            drawer.drawCosts(p.getValue(), moneyPos_x, moneyPos_y, game.getShop().checkMoney(p.getValue()));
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
                    drawer.drawUser(shopTemp.get(posShop).getPosition()[1]*Global.CaseWidth + Global.minLeft, shopTemp.get(posShop).getPosition()[0]*Global.CaseHeight + Global.minTop);
                }

                if (!game.isInBattle() && game.getNumWaves() < game.getWaves().size()){
                    for (ArrayList<int[]> paths : game.getMovementManager().getPaths(game.getProtoHero(), game.getMap()) ){
                        for (int i=1; i<paths.size()-1; i++){
                            drawer.drawCase(paths.get(i)[1]*Global.CaseWidth + Global.minLeft, paths.get(i)[0]*Global.CaseHeight + Global.minTop);
                        }
                    }
                }

                drawer.drawUserMoney(game.getShop().getMoney());
                drawer.drawHealth(game.getPV(), Global.MaxHealth);
                drawer.drawMode(game.isInBattle());
                drawer.drawControls();

                screen.refresh();

                if (game.isInBattle()) {
                    Thread.sleep(gameSpeed);
                } else {
                    Thread.sleep(16);
                }
            }

            screen.stopScreen(); // Fermeture propre

        }  catch (IOException | InterruptedException e) {
                e.printStackTrace();
                try {
                    Thread.sleep(5000); // Garde la fenêtre ouverte 5 secondes pour lire l'erreur
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }
    }
}


