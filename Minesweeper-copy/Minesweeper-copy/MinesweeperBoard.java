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
    private int totalBlanks = -1;
    private int totalMines = 0;
    private int flags = 0;
    private int timer = 0;
    private int randomIndex;
    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MinesweeperBoard()
    {    
        super(512, 512, 1); 
        prepare();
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
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        int x = 16;
        int y = 16;
        int m = 0;
        int n = 0;
        int n2 = 0;
        minesweeperBoard = new String [16][16];
        for (int row = 0; row < 16; row++)
        {
            for (int col = 0; col < 16; col++)
            {
                if (Greenfoot.getRandomNumber(5) == 1) {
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
        }/*
         * this next section is to see which tiles are mines for testing
         */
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
}
