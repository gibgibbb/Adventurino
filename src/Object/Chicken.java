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
 * @author gibgib
 */
public class Chicken extends Entity{
    
    public Chicken(GamePanel gp){
        super(gp);
        
        name = "chimken";
        hitBox.x = 5;
        hitBox.y = 18;
        hitBox.width = 42;
        hitBox.height = 30;
        solidAreaDefaultX = hitBox.x;
        solidAreaDefaultY = hitBox.y;
        
        getImage();
        setDialogue();
    }
    
    public void getImage(){
        chicken1 = setup("/objects/chimken", gp.tileSize, gp.tileSize);
    }
    
    @Override
    public void draw(Graphics2D g2){
        drawChicken(g2);
    }
    
    public void setDialogue(){
        dialogues[0] = "WINNER WINNER CHICKEN DINNEEER";
    }
    
    public boolean use(Entity entity){
        gp.gameState = gp.endingState
                ;
        gp.csManager.sceneNum = gp.csManager.ending;
        return true;
    }
    
}
