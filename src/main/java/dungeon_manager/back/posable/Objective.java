package dungeon_manager.back.posable;

import dungeon_manager.front.Drawer;

public class Objective extends Posable {

    private String type;

    public Objective(String type){
        super(0);
        this.type = type;
        super.value = -1;
    }

    @Override
    public String getName() {
        return type;
    }

    @Override
    public int sellValue() {
        return value;
    }

    @Override
    public void upgrade() {
    }

    @Override
    public void upgrade_value() {
    }

    @Override
    public boolean crossable() {
        return true;
    }

    @Override
    public boolean walkable() {
        return true;
    }

    public String getType() {
        return type;
    }

    @Override
    public Objective copy() {
        return new Objective(getType());
    }

    @Override
    public void accept(Drawer drawer) {
        drawer.drawObjective(this, this.getPosition()[0] ,this.getPosition()[1]);
    }

}
