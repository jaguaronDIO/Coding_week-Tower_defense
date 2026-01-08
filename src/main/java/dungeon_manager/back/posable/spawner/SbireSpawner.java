package main.java.dungeon_manager.back.posable.spawner;

import main.java.dungeon_manager.front.Drawer;

public class SbireSpawner extends Spawner {

    public SbireSpawner(int level) {
        super(level);

    }

    @Override
    public SbireSpawner copy() {}

    @Override
    public int sell(){}

    @Override
    public int upgrade(){}

    @Override
    public void accept(Drawer drawer){}

    @Override
    public String getName() {
        return "Sbire Spawner";
    }
}
