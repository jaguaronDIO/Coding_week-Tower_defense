package dungeon_manager.back.unit.Monster;

import java.util.ArrayList;

import dungeon_manager.back.Global;
import dungeon_manager.back.movement.ShortestPathStrategy;
import dungeon_manager.back.unit.Unit;
import dungeon_manager.front.Drawer;

public class Sbire extends Monster {

    public Sbire(String type, int[] position) {
        super(type, position);
        super.damage = 10;
        super.health = 60;
        super.depCooldown = 5;
        super.currentCooldown = 5;
        super.atkCooldown = 5;
        super.currentAtkCooldown = 5;
        super.range = 2;
        super.triggerRange = 3;

    }

    @Override
    public Sbire copy() {
       return new Sbire(this.type, this.position);
    }


    public void accept(Drawer drawer) {
        drawer.drawSbire(this, this.getPosition()[1]* Global.CaseWidth + Global.minLeft, this.getPosition()[0]*Global.CaseHeight + Global.minTop);
    }
}
