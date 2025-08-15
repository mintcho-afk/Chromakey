import java.awt.*;
import java.awt.font.*;
import java.awt.geom.*;
import java.io.File;
import java.awt.image.BufferedImage;
import java.text.*;
import java.util.*;
import java.util.List; // resolves problem with java.awt.List and java.util.List

/**
 * A class that represents a picture.  This class inherits from 
 * SimplePicture and allows the student to add functionality to
 * the Picture class.  
 * 
 * Copyright Georgia Institute of Technology 2004-2005
 * @author Barbara Ericson ericson@cc.gatech.edu
 */
public class Picture extends SimplePicture 
{
  ///////////////////// constructors //////////////////////////////////
  
  /**
   * Constructor that takes no arguments 
   */
  public Picture ()
  {
    /* not needed but use it to show students the implicit call to super()
     * child constructors always call a parent constructor 
     */
    super();  
  }
  
  /**
   * Constructor that takes a file name and creates the picture 
   * @param fileName the name of the file to create the picture from
   */
  public Picture(String fileName)
  {
    // let the parent class handle this fileName
    super(fileName);
  }
  
  /**
   * Constructor that takes the width and height
   * @param width the width of the desired picture
   * @param height the height of the desired picture
   */
  public Picture(int width, int height)
  {
    // let the parent class handle this width and height
    super(width,height);
  }
  
  /**
   * Constructor that takes a picture and creates a 
   * copy of that picture
   */
  public Picture(Picture copyPicture)
  {
    // let the parent class do the copy
    super(copyPicture);
  }
  
  /**
   * Constructor that takes a buffered image
   * @param image the buffered image to use
   */
  public Picture(BufferedImage image)
  {
    super(image);
  }
  
  ////////////////////// methods ///////////////////////////////////////
  
  /**
   * Method to return a string with information about this picture.
   * @return a string with information about the picture such as fileName,
   * height and width.
   */
  public String toString()
  {
    String output = "Picture, filename " + getFileName() + 
      " height " + getHeight() 
      + " width " + getWidth();
    return output;
    
  }
 
  public static void main(String[] args) 
  {
     String fileName = "mouse1.png";
        Picture p1 = new Picture(fileName);
        
        // load shirt & background picture
        Picture background = new Picture("mouse2.png");
        Picture shirt = new Picture("mouse3.png");

        

        // Determine suitable threshold values for green and blue
        int greenThreshold = 100; // Adjust as needed
        int blueThreshold = 50;  // Adjust as needed

       p1.chromakeyGreen(p1, background, greenThreshold);
        
        p1.chromakeyBlue(p1, shirt, blueThreshold);

        // Display the modified image
        p1.explore();}
     
  public void chromakeyGreen(Picture image, Picture background, int threshold)
  {
      for (int x = 0; x < image.getWidth(); x++)
      {
          for (int y = 0; y < image.getHeight(); y++)
          {
              Pixel pixel = image.getPixel(x, y);
              
              int greenThreshold = threshold;
              int red = pixel.getRed();
              int green = pixel.getGreen();
              int blue = pixel.getBlue();
              
              // check if pixel is green
              if (green >= 256 - greenThreshold && red < greenThreshold && blue < greenThreshold)
              {
                  // get that green pixel from the pic!
                  Pixel backgroundPixel = background.getPixel(x,y);
                  
                  // replace the pixel with new source pixel
                  pixel.setColor(backgroundPixel.getColor());
              }
          }
      }
  }
public void chromakeyBlue(Picture image, Picture shirt, int threshold)
  {
      for (int x = 0; x < image.getWidth(); x++)
      {
          for (int y = 0; y < image.getHeight(); y++)
          {
              Pixel pixel = image.getPixel(x,y);
              
              int blueThreshold = threshold;
              int red = pixel.getRed();
              int green = pixel.getGreen();
              int blue = pixel.getBlue();
              
              // check if pixel is blue
              if (blue >= 256 - blueThreshold && red < blueThreshold && green < blueThreshold)
              {
                  // get that blue pixel from the pic!
                  Pixel shirtPixel = shirt.getPixel(x,y);
                  
                  // replace the pixel with new source pixel
                  pixel.setColor(shirtPixel.getColor());
              }
          }
      }
      }
  }
  

 