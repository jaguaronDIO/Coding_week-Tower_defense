package main.java.dungeon_manager.back.posable.turret;

import main.java.dungeon_manager.front.Drawer;

public class MachineGunTurret extends Turret {

    public MachineGunTurret(){
        this.damage = 50;
        this.attackCooldown = 20;
        this.range = 10;
        super.value = 15;
    }

    @Override
    public int sell() {
        return (int) (super.value*0.8);
    }

    @Override
    public int upgrade() {
        super.level += 1;
        this.damage = (int) (damage*1.2);
        this.attackCooldown = (int) (attackCooldown*0.8);
        return (int) (value*1.4);
    }

    @Override
    public void accept(Drawer drawer) {
        drawer.drawMachineGunTurret(this, this.getPosition()[0] ,this.getPosition()[1]);
    }

}
