/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import Main.GamePanel;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;
/**
 *
 * @author dkent
 */
public class NPC_Shark extends Entity{
    
    public NPC_Shark(GamePanel gp){
        super(gp);
        direction = "right";
        speed = 0;
        getImage();
        setDialogue();
    }
    
     public void getImage(){
        try{
            
 
            left1 = ImageIO.read(getClass().getResourceAsStream("/NPC/leftSharkStr.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/NPC/leftShark.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/NPC/rightSharkStr.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/NPC/rightShark.png"));
            
        }catch(IOException e){
            e.printStackTrace();
        }
    }
     
     public void setDialogue(){
         dialogues[0] = "Welcome, traveler, to our sorrowful shores,\n Malapascua island... ";
         dialogues[1] = "The once pristine beauty of these islands\n has succumbed to the relentless tide of\n pollution.";
         dialogues[2] = "Trash chokes our beaches..... \n*groans*\n";
         dialogues[3] = "I see you are suffering just like me...\nYou must be hungry.... Well there's a house\nup ahead, just follow the road.";
         dialogues[4] = "Although.....";
         dialogues[5] = "To progress, you must confront these blights\nthat torment us sea creatures, go collect me\n3 pieces of garbage";
         dialogues[6] = "...........";
         dialogues[7] = "You must be too hungry to even think of\neating me huh?";
         dialogues[8] = "hahahaha *coughs*";
         dialogues[9] = "Fret not for the house up ahead has very savory\nchicken that even I wish to partake in it's taste";
         dialogues[10] = "After picking up 3 garbages, i shall give you\n1 of the 3 keys needed to unlock the door of\nthe house";
         dialogues[10] = "hahaha it's all magic young lad. I see that\nlook in your face, how am i talking eve though\nI'm dead.";
         dialogues[10] = "Just as how I used magic to talk to you. The\nkey will magically appear in your pockets after\npicking up 3 trashes";
         dialogues[11] = "Go forth, brave one,\nfor the fate of us sea creatures, this island....\nand your stomach rests in your hands!";
     }
     
     
     @Override
    public void update(){
        spriteCounter++;
        if(spriteCounter > 300){
            if(spriteNum == 1){
                spriteNum = 2;
            }else if(spriteNum == 2){
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
    }
     
     public void setAction(){
         
         actionLockCounter ++;
         if(actionLockCounter == 300){
             Random random = new Random();
         int i = random.nextInt(100)+1;
         
         if(i<=50){
             direction = "right";
         }
         if(i> 50 && i<=100){
             direction =  "left";
         }
         
         actionLockCounter = 0;
         }
         
     }
     
     public void speak(){
        
        super.speak();
        if(dialogueIndex == 12){
            gp.questManager.startQuest("Shark's Plea");
        }

        
        //  if we talk to shark in the opposite direction, he will face us
        switch(gp.player.direction){
            case "left":
                direction = "right";
                break;
            case "right":
                direction = "left";
                break;
        }
        
     }
    
}
