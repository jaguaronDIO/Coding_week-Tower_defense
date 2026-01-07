package main.java.dungeon_manager.gameFactory;

import main.java.dungeon_manager.back.Game;
import main.java.dungeon_manager.back.Waves;

public interface GameFactory {
    Game createGame();
    void createMap();
    void createShop();
    Waves createWave(int nb_wave, int[] Entrance);
    void createWaves();




}
