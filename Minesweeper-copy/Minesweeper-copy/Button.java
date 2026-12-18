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
    private GreenfootImage pick1 = new GreenfootImage("Tile -1 Select.png");
    private GreenfootImage pick2 = new GreenfootImage ("Tile Compass Select.png");
    private GreenfootImage pick3 = new GreenfootImage ("Tile Diagonal Select.png");
    private GreenfootImage pick4 = new GreenfootImage ("Tile 9 Select.png");
    private GreenfootImage pick5 = new GreenfootImage ("Tile nuke Select.png");
    private GreenfootImage pick6 = new GreenfootImage ("Tile i Select.png");
    static int minusOne = 0;
    static int tileCompass = 0;
    static int diagonal = 0;
    static int nineTile = 0;
    static int nukeTile = 0;
    static int iTile = 0;
    public Button()
    {
        index = Greenfoot.getRandomNumber(3);
    }
    public void act()
    {
        if (getWorld() instanceof BetweenRounds){
            if (index == 0){
                setImage(pick1);
                if (Greenfoot.mouseClicked(this)){
                    BetweenRounds.choice = 1;
                    minusOne++;
                    Greenfoot.setWorld(new Curses());
                }
            }else if (index == 1){
                setImage(pick2);
                if (Greenfoot.mouseClicked(this)){
                    BetweenRounds.choice = 2;
                    tileCompass++;
                    Greenfoot.setWorld(new Curses());
                }
            }else if (index == 2){
                setImage(pick3);
                if (Greenfoot.mouseClicked(this)){
                    BetweenRounds.choice = 3;
                    diagonal++;
                    Greenfoot.setWorld(new Curses());
                }
            }
        }else if (getWorld() instanceof Curses){
            if (index == 0){
                setImage(pick4);
                if (Greenfoot.mouseClicked(this)){
                    Curses.choice = 1;
                    nineTile++;
                    Greenfoot.setWorld(new MinesweeperBoard(true));
                }
            }else if (index == 1){
                setImage(pick5);
                if (Greenfoot.mouseClicked(this)){
                    Curses.choice = 2;
                    nukeTile++;
                    Greenfoot.setWorld(new MinesweeperBoard(true));
                }
            }else if (index == 2){
                setImage(pick6);
                if (Greenfoot.mouseClicked(this)){
                    Curses.choice = 3;
                    iTile++;
                    Greenfoot.setWorld(new MinesweeperBoard(true));
                }
            }
        }
    }
    public static void resetRunState()
    {
        minusOne = 0;
        tileCompass = 0;
        diagonal = 0;
        nineTile = 0;
        nukeTile = 0;
        iTile = 0;
        BetweenRounds.choice = 0;
        Curses.choice = 0;
    }
}

