/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Object;

import Entity.Entity;
import Main.GamePanel;
import java.awt.Graphics2D;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 *
 * @author gibgib
 */
public class OBJ_Trash extends Entity {

    public OBJ_Trash(GamePanel gp) {
        super(gp); // Call the superclass constructor

        // Set other properties if needed
        name = "trash";
        hitBox.x = 5;
        hitBox.y = 18;
        hitBox.width = 42;
        hitBox.height = 30;
        solidAreaDefaultX = hitBox.x;
        solidAreaDefaultY = hitBox.y;
        
        getImage();
    }
    
    public void getImage(){
        trash1 = setup("/objects/trash", gp.tileSize, gp.tileSize);
    }
    
    @Override
    public void draw(Graphics2D g2){
        drawTrash(g2);
    }
}
