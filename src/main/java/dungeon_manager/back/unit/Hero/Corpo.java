package dungeon_manager.back.unit.Hero;

import java.util.ArrayList;

import dungeon_manager.back.Global;
import dungeon_manager.back.movement.ShortestPathStrategy;
import dungeon_manager.back.unit.Hero.Hero;
import dungeon_manager.front.Drawer;

public class Corpo extends Hero {

    public Corpo(String type, int[] position) {
        super(type, position);
        super.damage = Global.baseDamage;
        super.health = Global.baseHealth;
        super.damageToBase = 1;
        super.depCooldown = Global.baseCooldown;
        super.currentCooldown = Global.baseCooldown;
        super.atkCooldown = Global.baseCooldown;
        super.currentAtkCooldown = Global.baseCooldown;
        super.value = (int) (Global.baseValue * 0.05);
        super.range = 3;
        super.triggerRange = 3;
        super.movements = new ArrayList<>();
        super.movementStrategy = new ShortestPathStrategy();
    }

    @Override
    public Corpo copy() {
        Corpo corpo = new Corpo(this.type, this.position);
        corpo.movements = new ArrayList<int[]>(this.movements.size());
        corpo.movements.addAll(this.movements);
        corpo.currentMovement = currentMovement;
        corpo.inCombat = false;
        corpo.movementStrategy = movementStrategy;
        return corpo;
    }


    public void accept(Drawer drawer) {
        drawer.drawCorpo(this, this.getPosition()[1] + Global.minLeft, this.getPosition()[0] + Global.minTop);
    }
}
