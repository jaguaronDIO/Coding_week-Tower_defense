package dungeon_manager.back.posable.trap;

import dungeon_manager.back.Global;
import dungeon_manager.front.Drawer;

public class SpikeTrap extends Trap{

    public SpikeTrap(int max_level){
        super(max_level);
        super.damage = (int) (Global.baseHealth*0.8);
        this.cooldown = Global.baseCooldown*3 + Global.secondCooldown*3;
        this.currentCooldown =this.cooldown;
        super.value = (int) (Global.baseValue * 2.5 * 1.5 );
        super.dangerosity = 6;
    }

    @Override
    public String getName() {
        return "Piège à piques";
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
    public SpikeTrap copy() {
        return new SpikeTrap(this.max_level);
    }


    @Override
    public void accept(Drawer drawer) {
        drawer.drawSpikeTrap(this, this.getPosition()[1]* Global.CaseWidth + Global.minLeft , this.getPosition()[0]* Global.CaseHeight + Global.minTop);
    }

    @Override
    public int attack(){
        if (super.currentCooldown == 0) {
            this.isAttacking = true;
            return damage;
        } else {
            this.isAttacking = false;
            return 0;
        }
    }

    @Override
    public void act(boolean TouchingHero){
        if (super.currentCooldown > Global.baseCooldown*3) {
            this.decreaseCurrentCooldown();
        }
        if(TouchingHero){
            if(this.currentCooldown == 0){
                this.resetCurrentCooldown();
            } else if(super.currentCooldown <= Global.baseCooldown*3){
                this.decreaseCurrentCooldown();
            }
        }
    };


}
