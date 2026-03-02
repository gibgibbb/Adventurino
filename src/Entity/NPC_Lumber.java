/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import Main.GamePanel;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;

/**
 *
 * @author gibgib
 */
public class NPC_Lumber extends Entity{
    public NPC_Lumber(GamePanel gp){
        super(gp);
        direction = "right";
        speed = 0;
        getImage();
        setDialogue();
        
    }
    
     public void getImage(){
        try{
            
 
            left1 = ImageIO.read(getClass().getResourceAsStream("/NPC/lumber.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/NPC/lumber.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/NPC/lumber.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/NPC/lumber.png"));
            
        }catch(IOException e){
            e.printStackTrace();
        }
    }
     
    public void setDialogue(){
        dialogues[0] = "Gah! This blasted King Slime!";
        dialogues[1] = "Hey there, young one! Come over here!";
        dialogues[2] = "These slimes have been causing me endless\ntrouble,chasing me away when I'm trying \nto work.";
        dialogues[3] = "I can't even chop a tree in peace without them\nshowing up.";
        dialogues[4] = "It's like they know exactly when to appear,\nright when I'm busy.";
        dialogues[5] = "Could you help me out?\nI need you to take down that King Slime.";
        dialogues[6] = "That big slime has been wrecking my work,\nand I need its slime goo.";
        dialogues[7] = "I use the goo to protect my trees and plants\nfrom pests.";
        dialogues[8] = "You'd be doing me a huge favor, kid.";
        dialogues[9] = "Don't let its size fool you, it's dangerous!";
        dialogues[10] = "Bring me back some of its goo, and I'll have\nsomething special for you.";
        dialogues[11] = "The reward will appear in your pockets as you\npick it up inside the King Slime, a key.";
        dialogues[12] = "I'll be here, waiting. Good luck, and watch out\nfor that slime!";
    }
     
    @Override
     public void speak(){
        
        super.speak();
        if(dialogueIndex == 12){
            gp.questManager.startQuest("LumberMan's Dilemma");
        }
        
     }
     
     @Override
    public void draw(Graphics2D g2) {
        BufferedImage image = null;

        switch (direction) {
            case "left" -> image = left1;
            case "right" -> image = right1;
        }

        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        float enlargedSize = gp.tileSize * 1.8f; // Adjust the multiplier as needed for the desired size

        g2.drawImage(image, screenX, screenY, (int)enlargedSize, (int)enlargedSize, null);
    }
}
