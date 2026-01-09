package dungeon_manager.back.unit.Monster;

import java.util.ArrayList;

import dungeon_manager.back.Global;
import dungeon_manager.back.movement.ShortestPathStrategy;
import dungeon_manager.back.unit.Unit;
import dungeon_manager.front.Drawer;

public class Sbire extends Monster {

    public Sbire(String type, int[] position) {
        super(type, position);
        super.damage = (int) (Global.baseDamage*0.1);
        super.health = Global.baseHealth*2;
        super.depCooldown = Global.baseCooldown;
        super.currentCooldown = Global.baseCooldown;
        super.atkCooldown = Global.baseCooldown;
        super.currentAtkCooldown = Global.baseCooldown;
        super.range = 3;
        super.triggerRange = 3;

    }

    @Override
    public Sbire copy() {
       return new Sbire(this.type, this.position);
    }


    public void accept(Drawer drawer) {
        drawer.drawSbire(this, this.getPosition()[1] + Global.minLeft, this.getPosition()[0] + Global.minTop);
    }
}
