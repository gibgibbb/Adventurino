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
public class NPC_OldMan extends Entity{
    
    
    public NPC_OldMan(GamePanel gp){
        super(gp);
        direction = "left";
        speed = 0;
        getImage();
        setDialogue();
    }
    
    public void getImage(){
        try{
            
            left1 = ImageIO.read(getClass().getResourceAsStream("/NPC/oldman_left_1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/NPC/oldman_left_2.png"));
            
        }catch(IOException e){
            e.printStackTrace();
        }
    }
     
    public void setDialogue(){
        dialogues[0] = "My days! These pesky slimes..!!";
        dialogues[1] = "Hmm? Youngin, C'mere!!";
        dialogues[2] = "Let me tell ya, they've been a real bother lately,\nrunning away from me when I want them.";
        dialogues[3] = "Can't even enjoy a peaceful training without\nneeding them";
        dialogues[4] = "It's like they've got a knack for popping up away\nwhen I'm lost in thought, minding my own\nbusiness.";
        dialogues[5] = "Say, could you do an old man a favor?\nIf you could gather me some slime goo, about\nthree of 'em, I'd be mighty grateful.";
        dialogues[6] = "I use it as fuel for my magic, you see.";
        dialogues[7] = "Hmmm? I may not look like it but I sure am\na wizard!!";
        dialogues[8] = "HA HA HA HA HA HA!!\nThat look on your face!";
        dialogues[9] = "Phew... Well as I said, i need em slime goo\nfor my magic and right now I have none on me";
        dialogues[10] = "Well now I need you to give me 3 slime goos\nand don't worry I'll just be behind you\ncollecting em slime goo HE HE";
        dialogues[11] = "If you manage to do that,I might have a little\nsomething for ya in return. What do ya say?";
        dialogues[12] = "And don't worry, just for ya I'll use magic\nto teleport my reward into your pocket eh";
    }
    
    @Override
    public void update(){
        spriteCounter++;
        if(spriteCounter > 40){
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
            int i = random.nextInt(400)+1;

            if(i<=50){
                direction = "left";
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
            gp.questManager.startQuest("Old Man's Request");
        }
    }
    
}
