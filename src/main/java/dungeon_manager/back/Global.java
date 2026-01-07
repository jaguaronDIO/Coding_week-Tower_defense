package main.java.dungeon_manager.back;

public class Global {
    public static int mapNblines = 14;
    public static int mapNbCol = 10;
    public static int NbLvl = 5;
    public static int CaseHeight = 5;
    public static int CaseWidth = 5;
    public static int minLeft = 5;
    public static int minTop = 5;
    public static int shopWidth = 50;
    public static int playingZoneWidth = mapNbCol*CaseWidth;
    public static int playingZoneHeight = mapNblines*CaseHeight;
    public static int terminalWidth = playingZoneWidth + minLeft + shopWidth;
    public static int terminalHeight = playingZoneHeight + minTop*2;

}
