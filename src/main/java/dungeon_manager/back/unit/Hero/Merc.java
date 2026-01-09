package dungeon_manager.back.unit.Hero;

import java.util.ArrayList;

import dungeon_manager.back.Global;
import dungeon_manager.back.movement.ShortestPathStrategy;
import dungeon_manager.front.Drawer;

public class Merc extends Hero {

    public Merc(String type, int[] position) {
        super(type, position);
        super.damage = Global.baseDamage*2;
        super.health = Global.baseHealth*3;
        super.damageToBase = 1;
        super.depCooldown = (int) (Global.baseCooldown*1.5);
        super.currentCooldown = this.depCooldown;
        super.atkCooldown = Global.baseCooldown/2;
        super.currentAtkCooldown = this.atkCooldown;
        super.value = (int) (Global.baseValue * 0.05);
        super.range = 6;
        super.triggerRange = 6;
        super.movements = new ArrayList<>();
        super.movementStrategy = new ShortestPathStrategy();
    }

    @Override
    public Merc copy() {
        Merc merc = new Merc(this.type, this.position);
        merc.movements = new ArrayList<int[]>(this.movements.size());
        merc.movements.addAll(this.movements);
        merc.currentMovement = currentMovement;
        merc.inCombat = false;
        merc.movementStrategy = movementStrategy;
        return merc;
    }


    public void accept(Drawer drawer) {
        drawer.drawMerc(this, this.getPosition()[1] + Global.minLeft, this.getPosition()[0] + Global.minTop);
    }
}
