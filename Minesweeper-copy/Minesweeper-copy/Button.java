import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Write a description of class Button here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Button extends Actor
{
    int index;
    private GreenfootImage pick1;
    private GreenfootImage pick2;
    private GreenfootImage pick3;
    private GreenfootImage pick4;
    private GreenfootImage pick5;
    private GreenfootImage pick6;
    static int minusOne = 0;
    static int tileCompass = 0;
    static int diagonal = 0;
    static int nineTile = 0;
    static int nukeTile = 0;
    static int iTile = 0;
    BetweenRounds between;
    Curses c;
    public Button()
    {
        index = Greenfoot.getRandomNumber(3);
        between = (BetweenRounds) getWorld();
        c = (Curses) getWorld();
    }
    public void act()
    {
        pick1 = new GreenfootImage ("Tile -1 Select.png");
        pick2 = new GreenfootImage ("Tile Compass Select.png");
        pick3 = new GreenfootImage ("Tile Diagonal Select.png");
        pick4 = new GreenfootImage ("Tile 9 Select.png");
        pick5 = new GreenfootImage ("Tile nuke Select.png");
        pick6 = new GreenfootImage ("Tile i Select.png");
        MinesweeperBoard MinesweeperBoard = new MinesweeperBoard();
        Curses Curses = new Curses();
        if (index == 0){
            setImage(pick1);
            if (Greenfoot.mouseClicked(this)){
                between.choice = 1;
                minusOne++;
                Greenfoot.setWorld(Curses);
            }
        }
        if (index == 1){
            setImage(pick2);
            if (Greenfoot.mouseClicked(this)){
                between.choice = 2;
                tileCompass++;
                Greenfoot.setWorld(Curses);
            }
        }
        if (index == 2){
            setImage(pick3);
            if (Greenfoot.mouseClicked(this)){
                between.choice = 3;
                diagonal++;
                Greenfoot.setWorld(Curses);
            }
        }
        
        if (index == 0){
            setImage(pick4);
            if (Greenfoot.mouseClicked(this)){
                c.choice = 1;
                nineTile++;
                Greenfoot.setWorld(MinesweeperBoard);
            }
        }
        if (index == 1){
            setImage(pick5);
            if (Greenfoot.mouseClicked(this)){
                c.choice = 2;
                nukeTile++;
                Greenfoot.setWorld(MinesweeperBoard);
            }
        }
        if (index == 2){
            setImage(pick6);
            if (Greenfoot.mouseClicked(this)){
                c.choice = 3;
                iTile++;
                Greenfoot.setWorld(MinesweeperBoard);
            }
        }
    }
}
