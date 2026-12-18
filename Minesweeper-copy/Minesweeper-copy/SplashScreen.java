import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SplashScreen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SplashScreen extends World
{
    private int timer = 180;
    public SplashScreen(){    
        super(512, 512, 1); 
        buildScreen();
        prepare();
    }

    private void buildScreen(){
        GreenfootImage bg = new GreenfootImage(getWidth(), getHeight());
        bg.setColor(new Color(18, 22, 30));
        bg.fill();
        setBackground(bg);

        GreenfootImage logo = new GreenfootImage("VanierLogo.png");
        logo.scale(220, 110);
        drawCentered(logo, 75);

        drawCenteredText("GAME PROGRAMMING 1: 420-141-VA", 22, Color.WHITE, 235);
        drawCenteredText("Team Members:", 20, Color.LIGHT_GRAY, 280);
        drawCenteredText("Rafael Panesar & Samuel LeBeau-Seary", 20, Color.WHITE, 315);
        drawCenteredText("Loading...", 18, Color.GRAY, 445);
    }

    private void drawCenteredText(String text, int size, Color color, int y){
        GreenfootImage img = new GreenfootImage(text, size, color, new Color(0, 0, 0, 0));
        if (img.getWidth() > getWidth() - 32){
            double scale = (double) (getWidth() - 32) / img.getWidth();
            img.scale((int) (img.getWidth() * scale), (int) (img.getHeight() * scale));
        }
        drawCentered(img, y);
    }

    private void drawCentered(GreenfootImage img, int y){
        int x = (getWidth() - img.getWidth()) / 2;
        getBackground().drawImage(img, x, y);
    }

    public void act(){
        timer--;
        if (timer <= 0){
            Greenfoot.setWorld(new StartScreen());
        }
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
    }
}
