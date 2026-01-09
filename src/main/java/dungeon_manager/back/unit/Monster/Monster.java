package dungeon_manager.back.unit.Monster;

import dungeon_manager.back.Global;
import dungeon_manager.back.movement.MovementStrategy;

import dungeon_manager.back.unit.Unit;
import dungeon_manager.front.Drawer;

import java.util.ArrayList;

public abstract class Monster extends Unit {
    protected int[] originalPosition;
    protected int[] matricule;

    public Monster(String type, int[] position ) {
        super(type, position);
        this.originalPosition = position;
        this.matricule = Global.getCaseFromHeroPos(this.originalPosition);
    }

    public int[] getMatricule() {
        return this.matricule;
    }

    public void setMatricule(int[] matricule) {
        this.matricule = matricule;
    }

    public void setOriginalPosition(int[] originalPosition) {
        this.originalPosition = originalPosition;
        this.matricule = Global.getCaseFromHeroPos(this.originalPosition);

    }

    public void hasToDie(){
        this.setHealth(0);
    };

    @Override
    public int get_damage() {
        return damage;
    }

    public void getToOriginalPosition(){
        if(!inCombat){
            if(this.currentCooldown == 0){
                if(this.position[0] < this.originalPosition[0]){
                    this.position[0]++;
                    this.setDirection(Global.Bas);
                } else if(this.position[0] > this.originalPosition[0]){
                    this.position[0]--;
                    this.setDirection(Global.Haut);
                }
                if(this.position[1] < this.originalPosition[1]){
                    this.position[1]++;
                    this.setDirection(Global.Droite);
                } else if(this.position[1] > this.originalPosition[1]){
                    this.position[1]--;
                    this.setDirection(Global.Gauche);
                }
                this.resetCooldown();
            } else {
                this.decreaseCooldown();
            }

        }

        }


    @Override
    public abstract Monster copy() ;

    public abstract void accept(Drawer drawer);
}
