package dungeon_manager.back.posable.turret;

import dungeon_manager.back.Global;
import dungeon_manager.front.Drawer;

public class RightBaseTurret extends Turret {

    public RightBaseTurret(int max_level){
        super(max_level);
        this.damage = (int) Global.baseTurretDamage;
        this.attackCooldown = (int) Global.baseCooldown ;
        this.range = Global.CaseWidth * 8 + 3 ;
        this.direction = Global.Droite;
        this.atkRange = 0;
        super.value = (int) (Global.baseValue * 1.5 );
        super.active = true;
        super.dangerosity = 2;
    }

    @Override
    public String getName() {
        return "Tourelle Droite";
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
    public RightBaseTurret copy() {
        return new RightBaseTurret(this.level);
    }

    @Override
    public void accept(Drawer drawer) {
        drawer.drawRightBaseTurret(this, this.getPosition()[1]*Global.CaseWidth + Global.minLeft ,this.getPosition()[0]*Global.CaseHeight+ Global.minTop);
    }

}

