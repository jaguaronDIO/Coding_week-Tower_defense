package dungeon_manager.back.posable.trap;

import dungeon_manager.back.Global;
import dungeon_manager.front.Drawer;

public class SpikeTrap extends Trap{

    public SpikeTrap(int max_level){
        super(max_level);
        super.damage = 40;
        this.cooldown = 2;
        super.value = 15;
    }

    @Override
    public String getName() {
        return "Piège à piques";
    }

    @Override
    public boolean walkable() {
        return true;
    }


    @Override
    public int sell() {
        this.sold = true;
        return Math.toIntExact(Math.round(value*0.6));
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }

    public int getCooldown() {
        return cooldown;
    }

    @Override
    public int upgrade() {
        super.level += 1;
        super.setDamage((int) (super.getDamage()*1.5));
        this.cooldown = (int) (this.cooldown*0.9);
        this.value = (int) (this.value*1.4);
        return this.value;
    }

    @Override
    public SpikeTrap copy() {
        return new SpikeTrap(this.level);
    }


    @Override
    public void accept(Drawer drawer) {
        drawer.drawSpikeTrap(this, this.getPosition()[1]* Global.CaseWidth + Global.minLeft , this.getPosition()[0]* Global.CaseHeight + Global.minTop);
    }


}
