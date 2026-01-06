package main.java.dungeon_manager.back.posable.trap;

import main.java.dungeon_manager.front.Drawer;

public class SpikeTrap extends Trap{

    private int cooldown;

    public SpikeTrap(){
        super.damage = 40;
        this.cooldown = 100;
        super.value = 15;
    }

    @Override
    public int sell() {
        return Math.toIntExact(Math.round(value*0.6));
    }


    @Override
    public int upgrade() {
        super.level += 1;
        super.setDamage((int) (super.getDamage()*1.5));
        setCooldown((int) (getCooldown()*0.9));
        return Math.toIntExact(Math.round(value*1.4));
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }

    public int getCooldown() {
        return cooldown;
    }

    @Override
    public void accept(Drawer drawer) {
        drawer.drawSpikeTrap(this, this.getPosition()[0] ,this.getPosition()[1]);
    }

}
