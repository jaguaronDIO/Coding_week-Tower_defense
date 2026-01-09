package dungeon_manager.back.unit.Hero;

import java.util.ArrayList;

import dungeon_manager.back.Global;
import dungeon_manager.back.movement.SafestPathStrategy;
import dungeon_manager.back.movement.ShortestPathStrategy;
import dungeon_manager.front.Drawer;

public class Stan extends Hero {

    public Stan(String type, int[] position) {
        super(type, position);
        super.damage = Global.baseDamage/2;
        super.health = (int) (Global.baseHealth *0.9);
        super.damageToBase = 1;
        super.depCooldown = (int) (Global.baseCooldown/2);
        super.currentCooldown = this.depCooldown;
        super.atkCooldown = Global.baseCooldown/4;
        super.currentAtkCooldown = this.atkCooldown;
        super.value = (int) (Global.baseValue * 0.4);
        super.range = 5;
        super.triggerRange = 5;
        super.movements = new ArrayList<>();
        super.movementStrategy = new SafestPathStrategy();
    }

    @Override
    public Stan copy() {
        Stan stan = new Stan(this.type, this.position);
        stan.movements = new ArrayList<int[]>(this.movements.size());
        stan.movements.addAll(this.movements);
        stan.currentMovement = currentMovement;
        stan.inCombat = false;
        stan.movementStrategy = movementStrategy;
        return stan;
    }


    public void accept(Drawer drawer) {
        drawer.drawStan(this, this.getPosition()[1] + Global.minLeft, this.getPosition()[0] + Global.minTop);
    }
}
