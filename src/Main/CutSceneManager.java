/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Object.Chicken;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;

/**
 *
 * @author gibgib
 */
public class CutSceneManager {
    
    GamePanel gp;
    Graphics2D g2;
    public int sceneNum;
    public int scenePhase;
    int counter = 0;
    float alpha = 0f;
    int y;
    
    public final int NA = 0;
    public final int ending = 1;
    
    public CutSceneManager(GamePanel gp){
        this.gp = gp;
    }
    
    public void draw(Graphics2D g2){
        this.g2 = g2;
        
        switch(sceneNum){
            case ending -> sceneEnding();
        }
    }
    
    public void sceneEnding(){
        if(scenePhase == 0){
            gp.ui.npc = new Chicken(gp);
            scenePhase++;
        }
        if(scenePhase == 1){
            //Display dialogues
            gp.ui.drawDialogueScreen();
        }
        if(scenePhase == 2){
            scenePhase++;
        }
        if(scenePhase == 3){
           if(counterReached(300) == true){
               scenePhase++;
           } 
        }
        if(scenePhase == 4){
            alpha += 0.005f;
            if(alpha > 1f){
                alpha = 1f;
            }
           drawBlackBackground(alpha);
           
           if(alpha == 1){
               alpha = 0;
               scenePhase++;
           }
        }
    }
    
    public boolean counterReached(int target){
        boolean counterReached = false;
        
        counter++;
        if(counter > target){
            counterReached = true;
            counter = 0;
        }
        return counterReached;
    }
    public void drawBlackBackground(float alpha){
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        g2.setColor(Color.black);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
        
    }
}
