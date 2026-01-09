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
        this.maxMonster = 1;
        this.currentMonster = 0;
        this.spawnCooldown = Global.secondCooldown * 4;
        this.currentSpawnCooldown = Global.secondCooldown * 4;
        super.value = (int) (Global.baseValue * 2.5 );
        super.dangerosity = 5;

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
    public void upgrade(){
        if(this.level == 1){
            this.maxMonster = 2;
            this.value = (int) (this.value*1.4);
            super.dangerosity = super.dangerosity*2;
        } else {
            super.upgrade();
        }

    }

    @Override
    public void upgrade_value(){
        if(this.level == 1){
            this.value = (this.value*2);
        } else {
            super.upgrade_value();
        }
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
