package main.java.dungeon_manager.gameFactory;

import main.java.dungeon_manager.back.Game;
import main.java.dungeon_manager.back.Mappy;
import main.java.dungeon_manager.back.Waves;
import main.java.dungeon_manager.back.shop.Shop;

import java.util.ArrayList;
import java.util.Map;

public class GameFactoryLevel1 implements GameFactory {
    private Mappy mappy;
    private Shop shop;
    private ArrayList<Waves> waves;
    private ArrayList<Integer> timers;

    @Override
    public Game createGame(){};

    @Override
    public void createMap(){};

    @Override
    public void createShop(){};

    @Override
    public Waves createWave(int nb_wave){};

    @Override
    public void createWaves(){};
}
