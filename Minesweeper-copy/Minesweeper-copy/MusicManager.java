import greenfoot.GreenfootSound;

/**
 * Write a description of class MusicManager here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MusicManager  
{
    private static GreenfootSound bgm;
    private static boolean started = false;
    public static void ensurePlaying(String filename){
        if (!started){
            bgm = new GreenfootSound(filename);
            bgm.playLoop();
            started = true;
        }
    }
    public static void stop(){
        if (bgm != null){
            bgm.stop();
            started = false;
        }
    }
}
