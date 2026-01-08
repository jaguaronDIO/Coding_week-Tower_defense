package dungeon_manager.back;
import dungeon_manager.back.posable.Posable;
import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.turret.Turret;

import dungeon_manager.back.posable.Posable;

public class Case {
    private Posable pos;
    private boolean constructible;

    public Case() {
        this.pos = null;
        this.constructible = true;
    }

    public void setPos(Posable pos) {
        this.pos = pos;
    }

    public Posable getPos() {
        return pos;
    }

    public boolean isConstructible() {
        return constructible;
    }

    public void setConstructible(boolean constructible) {
        this.constructible = constructible;
    }

    //Note : construire ne coûte pas directement d'argent, l'argent n'est retiré que si on a réussi à construire et sera calculer à ce moment-là.
    public boolean construct(Posable pos,boolean inBattle) {
        if(inBattle){
            if (this.pos == null && this.constructible && pos != null && !(pos instanceof Turret)) {
                if(pos instanceof Wall){
                    return false;
                }
                this.pos = pos;
                return true;
            } else if ( pos instanceof Turret && this.constructible && this.pos instanceof Wall) {
                this.pos = pos;
                return true;
            }
            return false;
        } else {
           return this.construct(pos);
        }
    }
    //De base on considère ne pas être inBattle de base
    public boolean construct(Posable pos) {
        if (this.pos == null && this.constructible && pos != null && !(pos instanceof Turret)) {
            this.pos = pos;
            return true;
        } else if (this.pos instanceof Wall && this.constructible && pos instanceof Turret) {
            this.pos = pos;
            return true;
        }
        return false;
    }

    public int sell(boolean inBattle) {
        if(inBattle){
            if (this.pos != null && this.constructible) {
                if(this.pos instanceof Wall){
                    return -1;
                }
                int value = this.pos.sell();
                if (value > -1) {
                    if(this.pos instanceof Turret) {
                        this.pos = new Wall();
                    } else {
                        this.pos = null;
                    }
                    return value;
                }
            }
            return -1;
        } else {
            return this.sell();
        }

    }

    public int sell() {
        if (this.pos != null && this.constructible) {
            int value = this.pos.sell();
            if (value > -1) {
                if(this.pos instanceof Turret) {
                    Wall E = new Wall();
                    E.setPosition(new int[]{this.pos.getPosition()[0], this.pos.getPosition()[1]});
                    this.pos = E;
                } else {
                    this.pos = null;
                }
                return value;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.pos == null;
    }

    public boolean isCrossable(){
        //TODO : Comportement temporaire
        if (this.pos == null) {
            return true;
        }
        return pos.walkable();
    }

    public boolean isWalkable(){
        if (this.pos == null) {
            return true;
        }
        return pos.walkable();
    }
}
