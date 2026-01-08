package dungeon_manager.back.posable.spawner;

import dungeon_manager.front.Drawer;

public class SbireSpawner extends Spawner {

    public SbireSpawner(int level) {
        super(level);
        this.maxMonster = 5;
        this.currentMonster = 0;
        this.spawnCooldown = 20;
        this.currentSpawnCooldown = 20;
        super.value = 20;

    }

    @Override
    public SbireSpawner copy() {
        SbireSpawner sb = new SbireSpawner(this.level);
        sb.monster = this.monster.copy();
        return sb;
    }

    @Override
    public int sell(){
        this.sold = true;
        return Math.toIntExact(Math.round(value*0.6));

    }

    @Override
    public void accept(Drawer drawer){} //TODO

    @Override
    public String getName() {
        return "Sbire Spawner";
    }
}
