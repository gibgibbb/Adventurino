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
public class Chest extends Entity{
    
    public Chest(GamePanel gp){
        super(gp);
        
        name = "Chest";
        down1 = setup("objects/chest", gp.tileSize, gp.tileSize);
        
    }
    
}
