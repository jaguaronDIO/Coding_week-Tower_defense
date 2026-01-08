package dungeon_manager.back.unit.Hero;

import java.util.ArrayList;

import dungeon_manager.back.Global;
import dungeon_manager.back.movement.ShortestPathStrategy;
import dungeon_manager.back.unit.Hero.Hero;
import dungeon_manager.front.Drawer;

public class Corpo extends Hero {

    public Corpo(String type, int[] position) {
        super(type, position);
        super.damage = 20;
        super.health = 100;
        super.damageToBase = 1;
        super.depCooldown = 3;
        super.currentCooldown = 3;
        super.atkCooldown = 3;
        super.currentAtkCooldown = 3;
        super.value = 5;
        super.range = 10;
        super.triggerRange = 5;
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
        drawer.drawCorpo(this, this.getPosition()[1] + Global.CaseWidth + Global.minLeft, this.getPosition()[0]* Global.CaseHeight + Global.minTop);
    }
}
