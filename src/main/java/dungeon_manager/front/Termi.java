package main.java.dungeon_manager.front;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import main.java.dungeon_manager.back.Case;
import main.java.dungeon_manager.back.Game;
import main.java.dungeon_manager.back.Global;
import main.java.dungeon_manager.back.Waves;
import main.java.dungeon_manager.back.posable.Objective;
import main.java.dungeon_manager.back.posable.Posable;
import main.java.dungeon_manager.back.shop.Shop;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class Termi {

//    public static int[] userMoveMap(KeyStroke keyStroke, int[] playerPosition){
//        if (keyStroke.getKeyType() == KeyType.ArrowUp) {
//            playerPosition[1] = Math.max(Global.minTop, playerPosition[1] - Global.CaseHeight);
//        }
//        if (keyStroke.getKeyType() == KeyType.ArrowDown) {
//            playerPosition[1] = Math.min(Global.playingZoneHeight, playerPosition[1] + Global.CaseHeight);
//        }
//        if (keyStroke.getKeyType() == KeyType.ArrowLeft) {
//            playerPosition[0] = Math.max(Global.minLeft, playerPosition[0] - Global.CaseWidth);
//        }
//        if (keyStroke.getKeyType() == KeyType.ArrowRight) {
//            playerPosition[0] = Math.min(Global.playingZoneWidth, playerPosition[0] + Global.CaseWidth);
//        }
//        return playerPosition;
//    }
//
//    public static int[] userMoveShop(KeyStroke keyStroke, int[] posShop, Game game){
//        if (keyStroke.getKeyType() == KeyType.ArrowUp) {
//            posShop[0] = Math.max(0, posShop[0] - 1);
//        }
//        if (keyStroke.getKeyType() == KeyType.ArrowDown) {
//             posShop[0] = Math.min(game.getShop().getShop().size() - 1, posShop[0] + 1);
//        }
//        if (keyStroke.getKeyType() == KeyType.ArrowLeft) {
//            posShop[1] = Math.max(0, posShop[1] - 1);
//        }
//        if (keyStroke.getKeyType() == KeyType.ArrowRight) {
//            posShop[1] = Math.min(game.getShop().getShop().get(Global.keys[posShop[0]]).size() - 1, posShop[1] + 1);
//        }
//        return posShop;
//    }
//
//    public static void initialyzePosShop(Shop shop) {
//        int y = Global.minTop;
//        for (String listPosables : shop.getShop().keySet()) {
//            int x = Global.playingZoneWidth + Global.minLeft*2;
//            for (Posable posable : shop.getShop().get(listPosables)) {
//                posable.setPosition(new int[]{x, y});
//                x += Global.CaseWidth + Global.espaceShop;
//            }
//            y += Global.CaseHeight + Global.espaceShop;
//        }
//    }
//
//    public static void main(String[] args) {
//        try {
//            //Ici, on initialise tout ce qu'il faut pour le terminal
//
//            TerminalSize size = new TerminalSize(Global.terminalWidth, Global.terminalHeight);
//
//            Terminal terminal = new DefaultTerminalFactory().setInitialTerminalSize(size).createTerminal();
//            terminal.enterPrivateMode();
//
//            Screen screen = new TerminalScreen(terminal);
//            screen.startScreen();
//            screen.setCursorPosition(null);
//            screen.doResizeIfNecessary();
//            boolean keepRunning = true;
//            boolean wave = false;
//            boolean inShop = false;
//            int[] selected = null;
//            ArrayList<Posable> shopTemp = new ArrayList<>();
//            int[] posShop = new int[]{0,0};
//
//            //Et là on initialise un drawer, qui s'occupera de dessiner ce qu'il faut
//            Drawer drawer = new Drawer();
//            drawer.s = screen;
//
//            //Ici, il faudrait initialiser le jeu
//            int[] playerPosition = new int[]{Global.minLeft, Global.minTop};
//
//            Game game = new Game();
//
//            game.getMap().setOldTech(5, 9);
//            game.getMap().setEntrance(0, 0);
//            System.out.println(Arrays.toString(game.getMap().getEntrances().get(0)));
//            System.out.println(Arrays.toString(game.getMap().getOldTechPos()));
//
//
//            game.getCombatManager().setObjective(game.getMap().getOldTech());
//            ArrayList<Waves> waves = new ArrayList<>();
//            Waves wave1 = new Waves();
//            wave1.addNbSpawnCooldownInWaves(1, 10);
//            waves.add(wave1);
//            game.setWaves(waves);
//
//            initialyzePosShop(game.getShop());
//
//            while (keepRunning) {
//
//                screen.clear(); // Puis, on vide l'écran virtuel
//
//                KeyStroke keyStroke = screen.pollInput(); //Prends l'input
//
//                if (keyStroke != null) { //S'il y en a : réalise l'action associée
//                    if (keyStroke.getKeyType() == KeyType.Escape || keyStroke.getKeyType() == KeyType.EOF) {
//                        keepRunning = false;
//                    } else if (keyStroke.getKeyType() == KeyType.Enter || keyStroke.getKeyType() == KeyType.Backspace){
//                        if (inShop) {
//                            game.Purchase(selected[0], selected[1], game.getShop().getSelected(posShop[0], posShop[1]).copy());
//                            inShop = false;
//                        } else {
//                            inShop = true;
//                            selected = new int[]{playerPosition[1]/Global.CaseWidth - 1, playerPosition[0]/Global.CaseHeight - 1};
//                            System.out.println(Arrays.toString(selected));
//                            shopTemp = game.getShop().getCaseShop(game.getMap().getCase(selected[0], selected[1]).getPos());
//                        }
//                    } else {
//                        if (inShop) {
//                            userMoveShop(keyStroke, posShop, game);
//                        } else {
//                            userMoveMap(keyStroke, playerPosition);
//                            System.out.println(Arrays.toString(playerPosition));
//                        }
//                    }
//                }
//
//                if (inShop){
//                    for (String posableName : Global.keys){
//                        for (Posable p : game.getShop().getShop().get(posableName)){
//                            p.accept(drawer);
//                            int moneyPos_x =  p.getPosition()[0] + Global.getCaseCenter(p.getPosition())[0];
//                            int moneyPos_y = p.getPosition()[1] + Global.CaseHeight + Global.espaceShop;
//                            if (shopTemp != null) {
//                                drawer.drawMoney(p.getValue(), moneyPos_x, moneyPos_y, shopTemp.contains(p));
//                            } else {
//                                drawer.drawMoney(p.getValue(), moneyPos_x, moneyPos_y, false);
//                            }
//                        }
//                    }
//                }
//
//                // Ici, il faut gérer le jeu, ses positions, etc
//
//                // Ensuite, l'on dessine
//                //Game.accept(drawer)
////                wall.accept(drawer);
////                objective.accept(drawer);
////                machineGunTurret.accept(drawer);
////                spikeTrap.accept(drawer);
////                corpo.accept(drawer);
//
//                for (int x=0; x<Global.mapNblines; x++){
//
//                    for (int y=0; y<Global.mapNbCol; y++){
//                        int x_term = x*Global.CaseWidth;
//                        int y_term = y*Global.CaseHeight;
//                        if (game.getMap().getCase(x, y).getPos() == null){
//                            drawer.drawEmpty(x_term + Global.minLeft, y_term+Global.minTop);
//                        } else {
//                            game.getMap().getCase(x, y).getPos().accept(drawer);
//                        }
//                    }
//                }
//
//
//                drawer.drawUser(playerPosition[0], playerPosition[1]);
////                if (inShop){
////                    drawer.drawUser(shopTemp.get(0).getPosition()[0] + playerPosition[0], shopTemp.get(0).getPosition()[1] + playerPosition[1]);
////                }
//
//                screen.refresh();
//
//                Thread.sleep(16);
//            }
//
//            screen.stopScreen(); // Fermeture propre
//
//        } catch (IOException | InterruptedException e) {
//            e.printStackTrace();
//        }
//    }
}


