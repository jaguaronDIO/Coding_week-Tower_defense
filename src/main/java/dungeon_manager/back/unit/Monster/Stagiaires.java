package dungeon_manager.back.unit.Monster;

import java.util.ArrayList;

import dungeon_manager.back.Global;
import dungeon_manager.back.movement.ShortestPathStrategy;
import dungeon_manager.back.unit.Unit;
import dungeon_manager.front.Drawer;

public class Stagiaires extends Monster {

    public Stagiaires(String type, int[] position) {
        super(type, position);
        super.damage = (int) (Global.baseDamage*0.5);
        super.health = Global.baseDamage;
        super.depCooldown = Global.baseCooldown;
        super.currentCooldown = this.depCooldown;
        super.atkCooldown = (int) (Global.baseCooldown*0.8);
        super.currentAtkCooldown = this.atkCooldown;
        super.range = 4;
        super.triggerRange = 4;

    }

    @Override
    public Stagiaires copy() {
        return new Stagiaires(this.type, this.position);
    }


    public void accept(Drawer drawer) {
        drawer.drawStagiaires(this, this.getPosition()[1] + Global.minLeft, this.getPosition()[0] + Global.minTop);
    }
}
