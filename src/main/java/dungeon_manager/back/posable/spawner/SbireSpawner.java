package dungeon_manager.back.posable.spawner;

import dungeon_manager.back.Global;
import dungeon_manager.back.unit.Monster.Monster;
import dungeon_manager.back.unit.Monster.Sbire;
import dungeon_manager.front.Drawer;

public class SbireSpawner extends Spawner {

    public SbireSpawner(int level) {
        super(level);
        this.position = new int[]{0,0};
        this.monster = new Sbire("Sbire",this.position);
        this.maxMonster = 5;
        this.currentMonster = 0;
        this.spawnCooldown = 20;
        this.currentSpawnCooldown = 20;
        super.value = 20;

    }

    @Override
    public void setPosition(int[] position) {
        this.position = position;
        this.monster.setOriginalPosition(position);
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
    public void accept(Drawer drawer){
        drawer.drawSpawner(this, this.getPosition()[1]* Global.CaseWidth + Global.minLeft ,this.getPosition()[0]*Global.CaseHeight + Global.minTop);
    }

    @Override
    public String getName() {
        return "Sbire Spawner";
    }
}
