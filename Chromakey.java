
/**
 * Write a description of class Chromakey here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Chromakey
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class Chromakey
     */
    public Chromakey()
    {
        // initialise instance variables
        x = 0;
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public int sampleMethod(int y)
    {
        // put your code here
        return x + y;
    }public static void main(String[] args) 
    { 
        String fileName = "mouse1.png";
        Picture p1 = new Picture(fileName);
        
        // load shirt & background picture
        Picture background = new Picture("mouse2.png");
        Picture shirt = new Picture("mouse3.png");
        
        // determine threshold values for green & blue
        int greenThreshold = 50;
        int blueThreshold = 50;
        
        p1.chromakeyGreen(p1, background, greenThreshold);
        
        p1.chromakeyBlue(p1, shirt, blueThreshold);
        
        p1.explore();
    }
}
