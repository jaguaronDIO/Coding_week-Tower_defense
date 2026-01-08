package dungeon_manager.back.posable.turret;

import dungeon_manager.back.Global;
import dungeon_manager.front.Drawer;

public class MachineGunTurret extends Turret {

    public MachineGunTurret(int max_level){
        super(max_level);
        this.damage = 50;
        this.attackCooldown = 2;
        this.range = 10;
        this.direction = -1;
        this.atkRange = 0;
        super.value = 15;
        super.active = true;
    }

    @Override
    public String getName() {
        return "Mitrailleuse";
    }

    @Override
    public int sell() {
        this.sold = true;
        return (int) (super.value*0.8);
    }

    @Override
    public int upgrade() {
        super.level += 1;
        this.damage = (int) (damage*1.2);
        this.attackCooldown = (int) (attackCooldown*0.8);
        this.range = (int) (range*1.1);
        this.value = (int) (value*1.4);
        return value;
    }

    @Override
    public MachineGunTurret copy() {
        return new MachineGunTurret(this.level);
    }

    @Override
    public void accept(Drawer drawer) {
        drawer.drawMachineGunTurret(this, this.getPosition()[1]*Global.CaseWidth + Global.minLeft ,this.getPosition()[0]*Global.CaseHeight+ Global.minTop);
    }

}
