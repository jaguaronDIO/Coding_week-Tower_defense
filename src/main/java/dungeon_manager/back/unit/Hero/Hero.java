package dungeon_manager.back.unit.Hero;

import dungeon_manager.back.Global;
import dungeon_manager.back.movement.MovementStrategy;

import dungeon_manager.back.unit.Unit;
import dungeon_manager.front.Drawer;

import java.util.ArrayList;
import java.util.List;

public abstract class Hero extends Unit {

    protected ArrayList<int[]> movements;
    protected int damageToBase;
    protected int value;
    protected int[] currentMovement;
    protected int dist;
    protected MovementStrategy movementStrategy;

    public Hero(String type, int[] position ) {
        super(type, position);
    }

    public MovementStrategy getMovementStrategy(){
        return movementStrategy;
    }

    public void setMovementStrategy(MovementStrategy mvStrat){
        movementStrategy = mvStrat;
    }

    public int get_damage_base(){
        return damageToBase;
    }

    public ArrayList<int[]> getMovements() {
        return movements;
    }

    public void setMovements(ArrayList<int[]> movements) {
        this.movements = movements != null ? movements : new ArrayList<>();
        if (!this.movements.isEmpty()) {
            this.currentMovement = movements.get(0);
        } else {
            this.currentMovement = null;
        }
    }

    public int getvalue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    @Override
    public int get_damage() {
        return damage;
    }

    public int getDist(){
        return dist;
    }

    public void setDist(int dist){
        this.dist = dist;
    }

    public void move() {
        if (movements == null || movements.isEmpty()){
            return;
        }
        if (!inCombat) {
            if (this.currentCooldown == 0) {
                if (position[currentMovement[0]] < currentMovement[1]) {
                    position[currentMovement[0]]++;
                    if(currentMovement[0] == 0){
                        this.direction = Global.Bas;
                    } else {
                        this.direction = Global.Droite;
                    }
                } else if (position[currentMovement[0]] > currentMovement[1]) {
                    position[currentMovement[0]]--;
                    if(currentMovement[0] == 0){
                        this.direction = Global.Haut;
                    } else {
                        this.direction = Global.Gauche;
                    }
                }


                if (position[currentMovement[0]] == currentMovement[1]) {
                    movements.remove(0);
                    if (!movements.isEmpty()) {
                        currentMovement = movements.get(0);
                    }
                }
                this.resetCooldown();
            } else {
                this.decreaseCooldown();
            }
        }
    }


    @Override
    public abstract Hero copy() ;

    public abstract void accept(Drawer drawer);
}
