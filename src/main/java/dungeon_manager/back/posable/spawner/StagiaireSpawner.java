package dungeon_manager.back.posable.spawner;

import dungeon_manager.back.Global;
import dungeon_manager.back.unit.Monster.Monster;
import dungeon_manager.back.unit.Monster.Sbire;
import dungeon_manager.back.unit.Monster.Stagiaires;
import dungeon_manager.front.Drawer;

public class StagiaireSpawner extends Spawner {

    public StagiaireSpawner(int level) {
        super(level);
        this.position = new int[]{0,0};
        this.monster = new Stagiaires("Stagiaire",this.position);
        this.maxMonster = 7;
        this.currentMonster = 0;
        this.spawnCooldown = (int) (Global.baseCooldown*2);
        super.value = (int) (Global.baseValue * 2.5 );
        super.dangerosity = 5;

    }

    @Override
    public void setPosition(int[] position) {
        this.position = position;
        this.monster.setOriginalPosition(position);
    }

    @Override
    public StagiaireSpawner copy() {
        StagiaireSpawner sb = new StagiaireSpawner(this.max_level);
        sb.monster = this.monster.copy();
        return sb;
    }

    @Override
    public void upgrade(){
            this.maxMonster += 2;
            this.spawnCooldown = (int) (this.spawnCooldown*0.8);
            this.value = (int) (this.value*1.4);
            super.dangerosity = super.dangerosity*2;

    }

    @Override
    public void upgrade_value(){
        this.value = (this.value*2);
    }



    @Override
    public void accept(Drawer drawer){
        drawer.drawSpawner(this, this.getPosition()[1]* Global.CaseWidth + Global.minLeft ,this.getPosition()[0]*Global.CaseHeight + Global.minTop);
    }

    @Override
    public String getName() {
        return "Stagiaire Spawner";
    }
}
