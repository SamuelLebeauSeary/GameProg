import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class StartScreen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StartScreen extends World
{
    /**
     * Constructor for objects of class StartScreen.
     * 
     */
    public StartScreen()
    {    
        super(512, 512, 1); 
        buildScreen();
        MusicManager.ensurePlaying("bgm.mp3");
    }
    private void buildScreen(){
        GreenfootImage bg = new GreenfootImage(getWidth(), getHeight());
        bg.setColor(new Color(28, 30, 38));
        bg.fill();
        setBackground(bg);
        
        GreenfootImage titleFont = new GreenfootImage("RogueMiner", 42, Color.WHITE, new Color(0, 0, 0, 0));
        getBackground().drawImage(titleFont, (getWidth() - titleFont.getWidth()) / 2, 150);
        
        showText("Click anywhere or press SPACE to start", 256, 310);
    }
    public void act(){
        if (Greenfoot.mouseClicked(this) || Greenfoot.isKeyDown("space") || Greenfoot.isKeyDown("enter")) {
            Button.resetRunState();
            Greenfoot.setWorld(new MinesweeperBoard());
        }
    }
}
