/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

/**
 *
 * @author dkent
 */
public class UtilityTool {
    
    public BufferedImage scaleImage(BufferedImage original, int width, int height) {
            
            if (original == null) {
                throw new IllegalArgumentException("Original image is null");
            }
        
            BufferedImage scaledImage = new BufferedImage(width, height, original.getType());
	    Graphics2D g2 = scaledImage.createGraphics();
	    g2.drawImage(original, 0, 0, width, height, null);
	    g2.dispose();
	    
	    return scaledImage;
	}
    
}
