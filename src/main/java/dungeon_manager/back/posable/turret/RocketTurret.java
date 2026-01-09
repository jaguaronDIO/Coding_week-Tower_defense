package dungeon_manager.back.posable.turret;

import dungeon_manager.back.Global;
import dungeon_manager.front.Drawer;

public class RocketTurret extends Turret {

    public RocketTurret(int max_level){
        super(max_level);
        this.damage = (int) (Global.baseTurretDamage*0.5);
        this.attackCooldown = (int) Global.baseCooldown*4 ;
        this.range = Global.baseTurretRange + Global.addBaseRange;
        this.direction = -1;
        this.atkRange = 2;
        super.value = (int) (Global.baseValue * 1.5 * 3);
        super.active = true;
        super.dangerosity = 12;
    }

    @Override
    public String getName() {
        return "Lance Rouquette";
    }

    @Override
    public void upgrade() {
        super.level += 1;
        this.damage = (int) (damage*1.2);
        this.attackCooldown = (int) (attackCooldown*0.8);
        this.range = (int) (range*1.1);
        this.value = (int) (value*1.4);
        this.dangerosity = (int) (dangerosity*1.4);
    }



    @Override
    public RocketTurret copy() {
        return new RocketTurret(this.max_level);
    }

    @Override
    public void accept(Drawer drawer) {
        drawer.drawRocketTurret(this, this.getPosition()[1]*Global.CaseWidth + Global.minLeft ,this.getPosition()[0]*Global.CaseHeight+ Global.minTop);
    }

}
