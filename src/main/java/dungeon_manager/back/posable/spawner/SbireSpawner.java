package main.java.dungeon_manager.back.posable.spawner;

import main.java.dungeon_manager.front.Drawer;

public class SbireSpawner extends Spawner {

    public SbireSpawner(int level) {
        super(level);

    }

    @Override
    public SbireSpawner copy() {
        return null;
    }

    @Override
    public int sell(){
        return 0;

    }

    @Override
    public int upgrade(){
        return 0;

    }

    @Override
    public void accept(Drawer drawer){}

    @Override
    public String getName() {
        return "Sbire Spawner";
    }
}
