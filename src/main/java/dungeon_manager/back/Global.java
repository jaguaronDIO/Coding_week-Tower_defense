package dungeon_manager.back;

import dungeon_manager.back.posable.Wall;
import dungeon_manager.back.posable.trap.Trap;
import dungeon_manager.back.posable.turret.Turret;

public class Global {
    public static int mapNblines = 10;
    public static int mapNbCol = 14;
    public static int NbLvl = 4;
    public static int CaseHeight = 5;
    public static int CaseWidth = 5;
    public static int MaxHealth = 20;
    public static int Haut = 2;
    public static int Bas = 3;
    public static int Gauche = 0;
    public static int Droite = 1;

    public static int timePerFrame = 16; //En ms
    public static int secondCooldown = 62;
    public static int baseCooldown = 20; //1 action = 1/3 de secondes
    public static int baseHealth = 2000;
    public static int baseDamage = 110; //3 secondes = 9 actions pour qu'un monstre en tue un autre de bases
    public static int baseTurretDamage = 800; // Une tourelle tue 3 hero qui lui passes devant ( en 8 action soit le nombre d'avancée des mobs )
    public static int baseTurretRange =  2;
    public static int addBaseRange = 5; //De tel sorte que ce qui soit dit dessus reste vrai
    public static int baseValue = 8000;

    public static int [] getCaseCenter(int[] casePos){
        int[] res = new int[2];
        res[0] = casePos[0]*CaseWidth + CaseWidth/2;
        res[1] = casePos[1]*CaseHeight + CaseHeight/2;
        return res;
    }

    public static int [] getCaseUpLeft(int[] casePos){
        int[] res = new int[2];
        res[0] = casePos[0]*CaseWidth;
        res[1] = casePos[1]*CaseHeight;
        return res;
    }
    

    public static int [] getCaseFromHeroPos(int[] heroPos){
        int[] res = new int[2];
        res[0] = heroPos[0]/CaseWidth;
        res[1] = heroPos[1]/CaseHeight;
        return res;
    }

    public static int getmaxUpgrade(int level){
        if(level>=10) {
            return 4;
        }else if(level>=6){
            return 3;
        } else if(level >= 3){
            return 2;
        }
        return 1;
    }

    public static int minLeft = 5;
    public static int minTop = 5;
    public static int shopWidth = 100;
    public static int playingZoneWidth = mapNbCol*CaseWidth;
    public static int playingZoneHeight = mapNblines*CaseHeight;
    public static int terminalWidth = playingZoneWidth + minLeft + shopWidth;
    public static int terminalHeight = playingZoneHeight + minTop*2;
    public static int espaceShop = 3;
    public static Class<?>[] posClasses = new Class<?>[]{Turret.class, Trap.class, Wall.class};
    public static String Controls = "S: shop // Enter: buy // Backspace: sell // Space : upgrade // w: startLevel // Arrows: move // Escape: quit";
    public static String messageWin = " You win!";
    public static String messageLose = "You lose!";
}
