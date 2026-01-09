package dungeon_manager.back.posable.trap;

import dungeon_manager.back.Global;
import dungeon_manager.front.Drawer;

public class Caltrop extends Trap{

    public Caltrop(int max_level){
        super(max_level);
        super.damage = (Global.baseDamage/4);
        this.cooldown = Global.baseCooldown/2;
        super.value = (int) (Global.baseValue * 2.5 * 1.3 );
        super.dangerosity = 5;
    }

    @Override
    public String getName() {
        return "Chausse trape";
    }

    @Override
    public boolean walkable() {
        return true;
    }


    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }

    public int getCooldown() {
        return cooldown;
    }

    @Override
    public void upgrade() {
        super.level += 1;
        super.setDamage((int) (super.getDamage()*1.5));
        this.cooldown = (int) (this.cooldown*0.9);
        this.value = (int) (this.value*1.4);
        this.dangerosity = (int) (this.dangerosity*1.4);

    }


    @Override
    public Caltrop copy() {
        return new Caltrop(this.max_level);
    }


    @Override
    public void accept(Drawer drawer) {
        drawer.drawCaltrop(this, this.getPosition()[1]* Global.CaseWidth + Global.minLeft , this.getPosition()[0]* Global.CaseHeight + Global.minTop);
    }


}
