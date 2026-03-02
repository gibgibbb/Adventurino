/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Object;

import Entity.Entity;
import Main.GamePanel;
import java.awt.Graphics2D;

/**
 *
 * @author dkent
 */
public class Door extends Entity{
    
    public Door(GamePanel gp){
        super(gp);
        
        name = "Door";
        down1 = setup("/objects/door_sideways", gp.tileSize, gp.tileSize);
        collision = true;
        
        hitBox.x = 0;
        hitBox.y = 16;
        hitBox.width = 48;
        hitBox.height = 32;
        solidAreaDefaultX = hitBox.x;
        solidAreaDefaultY = hitBox.y;
    }
    
    public void getImage(){
        door1 = setup("/objects/trash", gp.tileSize, gp.tileSize);
    }
    @Override
    public void draw(Graphics2D g2){
        drawDoor(g2);
    }
}
