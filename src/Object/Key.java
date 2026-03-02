/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Object;

import Entity.Entity;
import Main.GamePanel;

/**
 *
 * @author dkent
 */
public class Key extends Entity{
    
    public Key(GamePanel gp){
        
        super(gp);
        
        name = "Key";
        down1 = setup("/objects/key", gp.tileSize, gp.tileSize);
        
        hitBox.x = 0;
        hitBox.y = 16;
        hitBox.width = 48;
        hitBox.height = 32;
        solidAreaDefaultX = hitBox.x;
        solidAreaDefaultY = hitBox.y;
    }
    
}
