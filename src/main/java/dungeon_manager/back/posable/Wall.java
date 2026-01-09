package dungeon_manager.back.posable;

import dungeon_manager.back.Global;
import dungeon_manager.front.Drawer;

public class Wall extends Posable {

    public Wall() {
        super(0);
        super.value = Global.baseValue;
        super.dangerosity = 999999;
    }

    @Override
    public String getName() {
        return "Mur";
    }

    @Override
    public int sellValue() {
        return Math.toIntExact(Math.round(super.value * 0.8));
    }

    @Override
    public void upgrade() {
        return;
    }

    @Override
    public void upgrade_value() {
        return;
    }

    @Override
    public boolean crossable() {
        return false;
    }

    @Override
    public boolean walkable() {
        return false;
    }

    @Override
    public void accept(Drawer drawer) {
        drawer.drawWall(this, this.getPosition()[1]* Global.CaseWidth + Global.minLeft , this.getPosition()[0]*Global.CaseHeight + Global.minTop);
    }

    @Override
    public Wall copy(){
        return new Wall();
    }
}
