import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
import java.util.ArrayList;
/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MinesweeperBoard extends World
{
    public String [] [] minesweeperBoard;
    private static boolean initializedOnce = false;
    private int totalBlanks = -1;
    private int totalMines = 0;
    private int flags = 0;
    private int timer = 0;
    private int randomIndex;
    private boolean nukeActive = false;
    private int nukeTicksRemaining = 0;
    private int nukeTilesRemaining = 0;
    private TileBlank armedNukeTile = null;
    private boolean armoredBossActive = false;
    private int armoredBossHp = 3;
    private List<TileBlank> armoredBossTiles = new ArrayList<>();
    private int armoredBossCenterCol = -1;
    private int armoredBossCenterRow = -1;
    private int armoredBossTimer = 1800;
    private int armoredBossMaxClicks = 3;
    private int armoredBossCoreHits = 0;
    private boolean[][] bossNeighborTriggered = new boolean[16][16];
    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MinesweeperBoard(){    
        super(512, 512, 1); 
        Button.resetRunState();
        resetBoardNukeAndBossState();
        prepare();
    }
    public MinesweeperBoard(boolean continuingRun){
        super(512, 512, 1);
        if (!continuingRun){
            Button.resetRunState();
        }
        resetBoardNukeAndBossState();
        prepare();
    }
    private void resetBoardNukeAndBossState(){
        nukeActive = false;
        nukeTicksRemaining = 0;
        nukeTilesRemaining = 0;
        armedNukeTile = null;
        
        armoredBossActive = false;
        armoredBossHp = 3;
        armoredBossTiles.clear();
        bossNeighborTriggered = new boolean[16][16];
        
        showText("", 256, 16);
        showText("", 256, 36);
    }
    public void act(){
        if (Button.iTile > 0){          
            timer++;
            if (timer >= 500){
              timer = 0;
              List<TileBlank> allBlanks = getObjects(TileBlank.class);
              ArrayList<TileBlank> revealedBlanks = new ArrayList<>();
              for (TileBlank t: allBlanks){
                    if (t.revealed == true){
                          revealedBlanks.add(t);
                      }
              }
              if (revealedBlanks.size() > 0){
                  randomIndex = Greenfoot.getRandomNumber(revealedBlanks.size());
                  TileBlank chosenTile = revealedBlanks.get(randomIndex);
                  chosenTile.hideTile();
                  totalBlanks++;
              }
            }
        }
        if (nukeActive){
            nukeTicksRemaining--;
            if (nukeTicksRemaining % 60 == 0){
                updateNukeHud();
            }
            if (nukeTicksRemaining <= 0){
                nukeActive = false;
                showText("", 256, 16);
                if (armedNukeTile != null){
                    armedNukeTile.detonateNuke();
                } else{
                    Greenfoot.setWorld(new GameOverWorld());
                }
            }
        }
        if (armoredBossActive) {
            armoredBossTimer--;
            if (armoredBossTimer % 60 == 0) {
                updateArmoredBossHud();
            }
            if (armoredBossTimer <= 0) {
                triggerBossGameOver("BOSS CORE MELTDOWN!");
            }
        }
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare(){
        int x = 16;
        int y = 16;
        int m = 0;
        int n = 0;
        int n2 = 0;
        minesweeperBoard = new String [16][16];
        for (int row = 0; row < 16; row++){
            for (int col = 0; col < 16; col++){
                if (Greenfoot.getRandomNumber(5) == 1){
                    TileMine tileMine = new TileMine();
                    addObject(tileMine, x + col * 32, x + row * 32);
                    minesweeperBoard [n][m] = "m";
                    n++;
                }
                else{
                    TileBlank tileBlank = new TileBlank();
                    addObject(tileBlank, x + col * 32, y + row * 32);
                    minesweeperBoard [n] [m] = "b";
                    n++;
                    totalBlanks++;
                }
            }
            m++;
            n = 0;
        }
        for (int row2 = 0; row2 < 16; ++row2){
            System.out.println(minesweeperBoard[0][n2] + " " +
            minesweeperBoard[1][n2] + " " +
            minesweeperBoard[2][n2] + " " +
            minesweeperBoard[3][n2] + " " +
            minesweeperBoard[4][n2] + " " +
            minesweeperBoard[5][n2] + " " +
            minesweeperBoard[6][n2] + " " +
            minesweeperBoard[7][n2] + " " +
            minesweeperBoard[8][n2] + " " +
            minesweeperBoard[9][n2] + " " +
            minesweeperBoard[10][n2] + " " +
            minesweeperBoard[11][n2] + " " +
            minesweeperBoard[12][n2] + " " +
            minesweeperBoard[13][n2] + " " +
            minesweeperBoard[14][n2] + " " +
            minesweeperBoard[15][n2]
            );
            n2++;
        }
        totalMines = 16 * 16 - totalBlanks;
        flags = totalMines;
        System.out.println(totalBlanks + " blanks");
        System.out.println(flags + " mines");
        initArmoredBoss();
    }
    public int getTotalBlanks(){
        return totalBlanks;
    }
    public int updateBlanks(){
        totalBlanks--;
        return totalBlanks;
    }
    public void addFlag(){
        flags--;
        System.out.println(flags);
    }
    public void removeFlag(){
        flags++;
        System.out.println(flags);
    }
    public boolean isNukeActive(){
        return nukeActive;
    }
    public void startNukeTimer(TileBlank sourceTile, int tilesRequired, int ticksAllowed){
        armedNukeTile = sourceTile;
        nukeActive = true;
        nukeTilesRemaining = tilesRequired;
        nukeTicksRemaining = ticksAllowed;
        updateNukeHud();
    }
    public void onTileUncoveredForNuke(){
        if (!nukeActive){
            return;
        }
        nukeTilesRemaining--;
        if (nukeTilesRemaining <= 0){
            nukeActive = false;
            nukeTilesRemaining = 0;
            nukeTicksRemaining = 0;
            if (armedNukeTile != null){
                armedNukeTile.nukeArmed = false;
                armedNukeTile = null;
            }
            showText("NUKE DEFUSED", 256, 16);
        }else{
            updateNukeHud();
        }
    }
    private void updateNukeHud(){
        int secondsLeft = (nukeTicksRemaining + 59) / 60;
        showText("NUKE: " + nukeTilesRemaining + " tiles | " + secondsLeft + "s", 256, 16);
    }
    public boolean isArmoredBossActive(){
        return armoredBossActive;
    }
    private void initArmoredBoss(){
        if (Button.nineTile <= 0){
            return;
        }
        armoredBossActive = true;
        armoredBossHp = 3;
        armoredBossTiles.clear();
        armoredBossTimer = 1800;
        armoredBossCoreHits = 0;
        
        armoredBossCenterCol = 2 + Greenfoot.getRandomNumber(12);
        armoredBossCenterRow = 2 + Greenfoot.getRandomNumber(12);
        bossNeighborTriggered = new boolean[16][16];
        for (int dr = -1; dr <= 1; dr++){
            for (int dc = -1; dc <= 1; dc++){
                int col = armoredBossCenterCol + dc;
                int row = armoredBossCenterRow + dr;
                int px = 16 + col * 32;
                int py = 16 + row * 32;

                List<TileMine> mines = getObjectsAt(px, py, TileMine.class);
                if (!mines.isEmpty()){
                    TileMine m = mines.get(0);
                    removeObject(m);
                    minesweeperBoard[col][row] = "b";
                    totalBlanks++;
                }
                List<TileBlank> blanks = getObjectsAt(px, py, TileBlank.class);
                TileBlank b;
                if (!blanks.isEmpty()){
                    b = blanks.get(0);
                    if (b.revealed){
                        totalBlanks++;
                    }
                }else{
                    b = new TileBlank();
                    addObject(b ,px, py);
                    totalBlanks++;
                }
                b.armoredBoss = true;
                b.flagged = false;
                b.revealed = false;
                b.setImage("Tile 9.png");
                armoredBossTiles.add(b);
                }
            }
        updateArmoredBossHud();
    }
    public void onTileRevealedForArmoredBoss(int col, int row)
    {
        if (!armoredBossActive){
            return;
        }
        int ringDist = Math.max(Math.abs(col - armoredBossCenterCol),Math.abs(row - armoredBossCenterRow));
        if (ringDist == 2 && !bossNeighborTriggered[col][row]) {
            bossNeighborTriggered[col][row] = true;
            damageArmoredBoss();
        }
    }
    private void damageArmoredBoss()
    {
        if (!armoredBossActive){
            return;
        }
        armoredBossHp--;
        if (armoredBossHp <= 0) {
            armoredBossActive = false;
            for (TileBlank b : armoredBossTiles) {
                b.armoredBoss = false;
                int col = b.getX() / 32;
                int row = b.getY() / 32;
                b.revealTile(col, row);
            }
            armoredBossTiles.clear();
            clearAllBoardText();
        } else {
            armoredBossTimer += 300;
            List<TileBlank> revealedBlanks = new ArrayList<>();
            for (TileBlank t : getObjects(TileBlank.class)) {
                if (t.revealed && !t.armoredBoss && !t.nukeArmed) {
                    revealedBlanks.add(t);
                }
            }
            int toHide = Math.min(2, revealedBlanks.size());
            for (int i = 0; i < toHide; i++) {
                int idx = Greenfoot.getRandomNumber(revealedBlanks.size());
                TileBlank victim = revealedBlanks.remove(idx);
                victim.hideTile();
                totalBlanks++;
            }
            List<TileBlank> hiddenBlanks = new ArrayList<>();
            for (TileBlank t : getObjects(TileBlank.class)){
                if (!t.revealed && !t.armoredBoss && !t.nukeArmed){
                    hiddenBlanks.add(t);
                }
            }
            if (!hiddenBlanks.isEmpty()){
                TileBlank target = hiddenBlanks.get(Greenfoot.getRandomNumber(hiddenBlanks.size()));
                int col = target.getX() / 32;
                int row = target.getY() / 32;
                int px = target.getX();
                int py = target.getY();
                
                removeObject(target);
                TileMine spawnedMine = new TileMine();
                addObject(spawnedMine, px, py);
                if (col >= 0 && col < 16 && row >= 0 && row < 16){
                    minesweeperBoard[col][row] = "m";
                }
            }
            totalBlanks = Math.max(0, totalBlanks - 1);
            totalMines++;
            flags++;
        }
        updateArmoredBossHud();
    }
    private void clearBossHud(){
        showText("", 256, 16);
        showText("", 256, 36);
        showText("", 256, 56);
    }
    private void updateArmoredBossHud(){
        if (!armoredBossActive || armoredBossHp <= 0){
            clearBossHud();
            return;
        }
        int secondsLeft = Math.max(0, (armoredBossTimer + 59) / 60);
        showText("ARMOR HP: " + armoredBossHp + " | MELTDOWN: " + secondsLeft + "s", 256, 36);
    }
    public int getArmoredBossHp(){
        return armoredBossHp;
    }
    public void onArmoredBossCoreClicked(){
        if (!armoredBossActive){
            return;
        }
        armoredBossCoreHits++;
        if (armoredBossCoreHits >= armoredBossMaxClicks){
            triggerBossGameOver("OVERLOADED");
        }else{
           int left = armoredBossMaxClicks - armoredBossCoreHits;
           showText("CORE UNSTABLE (" + left + " clicks to wipe)", 256, 56);
        }
    }
    private void triggerBossGameOver(String reason){
        armoredBossActive = false;
        showText(reason, 256, 36);
        Button.resetRunState();
        Greenfoot.setWorld(new GameOverWorld());
    }
    private void clearAllBoardText(){
        showText("", 256, 16);
        showText("", 256, 36);
        showText("", 256, 56);
        setBackground(new GreenfootImage(getWidth(), getHeight()));
    }
}
