package main.java.dungeon_manager.back;

import main.java.dungeon_manager.back.posable.Posable;

public class Case {
    private Posable pos;
    private boolean constructible;

    public Case() {
        this.pos = null;
        this.constructible = false;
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
    public boolean construct(Posable pos) {
        if (this.pos == null && this.constructible) {
            this.pos = pos;
            return true;
        }
        return false;
    }

    //Note : sell nous redonnes l'argent, -1 signifie qu'on a pas pu vendre ; TODO les calculs seront crées après les posable
    public int sell() {
        if (this.pos != null && this.constructible) { //TODO : rajouter un posable.getValue > -1 sinon le posable n'est pas vendable
            this.pos = null;
            return 0;
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.pos == null;
    }

    public boolean isCrossable(){
        //Note : TODO quand on aura les posable précis
        return true;
    }

    public boolean isWalkable(){
        //Note : TODO quand on aura les posable précis
        //Note : permet de différencier des chemins où l'on peut voler dessus
        return true;
    }
}
