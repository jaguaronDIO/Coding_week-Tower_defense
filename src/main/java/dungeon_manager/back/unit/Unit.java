package dungeon_manager.back.unit;

import dungeon_manager.front.Drawer;

public abstract class Unit {

    protected String type;
    protected int []position;
    protected int health;
    protected int damage;
    protected int depCooldown;
    protected int currentCooldown;
    protected int atkCooldown;
    protected int currentAtkCooldown;
    protected int range;
    protected int triggerRange;
    protected boolean inCombat;
    protected int direction;

    public Unit(String type, int[] position) {
        
        this.type = type;
        this.position = position;
    }

    public int getDirection() {
        return direction;
    }
    public void setDirection(int direction) {
        this.direction = direction;
    }

    public int getAtkCooldown() {
        return atkCooldown;
    }
    public void setAtkCooldown(int atkCooldown) {
        this.atkCooldown = atkCooldown;
    }

    public int getCurrentAtkCooldown() {
        return currentAtkCooldown;
    }

    public void resetCurrentAtkCooldown() {
        this.currentAtkCooldown = atkCooldown;
    }

    public void decreaseCurrentAtkCooldown() {
        this.currentAtkCooldown--;
    }

    public int getTriggerRange() {
        return triggerRange;
    }

    public void setTriggerRange(int triggerRange) {
        this.triggerRange = triggerRange;
    }

    public String getType() {
        return type;
    }

    public int[] getPosition() {
        return position;
    }

    public void setPosition(int[] position) {
        this.position = position;
    }

    public boolean isInCombat() {
        return inCombat;
    }

    public void setInCombat(boolean inCombat) {
        this.inCombat = inCombat;
    }

    public void setDepCooldown(int depCooldown) {
        this.depCooldown = depCooldown;
        this.currentCooldown = depCooldown;
    }

    public int getDepCooldown() {
        return depCooldown;
    }

    public int getCurrentCooldown() {
        return currentCooldown;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public int getRange() {
        return range;
    }

    public abstract int get_damage();

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void move(int direction){
        if(currentCooldown <= 0){
            switch (direction){
                case 0: position[0]--; break;
                case 1: position[0]++; break;
                case 2: position[1]--; break;
                case 3: position[1]++; break;
            }
            this.resetCooldown();
        } else {
            this.decreaseCooldown();
        }

    }

    public void resetCooldown(){
        this.currentCooldown = this.depCooldown;
    }

    public void decreaseCooldown(){
        this.currentCooldown--;
    }

    public abstract Unit copy();

    public abstract void accept(Drawer drawer);

    public int attack(){
        if(this.currentAtkCooldown == 0){
            this.resetCurrentAtkCooldown();
            return this.damage;
        } else {
            this.decreaseCurrentAtkCooldown();
            return 0;
        }
    }

}
