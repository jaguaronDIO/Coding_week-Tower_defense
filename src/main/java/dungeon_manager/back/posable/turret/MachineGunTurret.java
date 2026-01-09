package dungeon_manager.back.posable.turret;

import dungeon_manager.back.Global;
import dungeon_manager.front.Drawer;

public class MachineGunTurret extends Turret {

    public MachineGunTurret(int max_level){
        super(max_level);
        this.damage = (int) Global.baseTurretDamage/4;
        this.attackCooldown = (int) Global.baseCooldown/6 ;
        this.range = Global.baseTurretRange + (int) (Global.addBaseRange*1.5);
        this.direction = -1;
        this.atkRange = 0;
        super.value = (int) (Global.baseValue * 1.5 * 1.5);
        super.active = true;
        super.dangerosity = 3;
    }

    @Override
    public String getName() {
        return "Mitrailleuse";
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
    public MachineGunTurret copy() {
        return new MachineGunTurret(this.max_level);
    }

    @Override
    public void accept(Drawer drawer) {
        drawer.drawMachineGunTurret(this, this.getPosition()[1]*Global.CaseWidth + Global.minLeft ,this.getPosition()[0]*Global.CaseHeight+ Global.minTop);
    }

}
