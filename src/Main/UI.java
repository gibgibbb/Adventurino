/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;


import Entity.Entity;
import Object.Chicken;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import Object.Heart;
import Object.Key;
import Object.OBJ_Trash;
//import Oject.Key;
//import Oject.SuperObject;
import java.awt.BasicStroke;
/**
 *
 * @author dkent
 */
public class UI {
    
    GamePanel gp;
    Graphics2D g2;
    Font arial_40, arial_80B;
    BufferedImage keyImage, heart_full, heart_half, heart_blank;// for the heart image
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0; //  used to stop displaying text when it hits a certain amoutn
    public String currentDialogue = "";
    public int commandNum = 0;
    public int slotCol = 0;
    public int slotRow = 0;
    int subState = 0;
    Entity npc;

    public UI(GamePanel gp) {
        this.gp = gp;
        arial_40 = new Font("Arial", Font.PLAIN, 40);// Font Creation
        arial_80B = new Font("Arial", Font.BOLD, 80);

        //CREATE HUD OBJECT
        Key key = new Key(gp); //  can remove if not needed for gameplay
        keyImage = key.image;

        Entity heart = new Heart(gp);
        heart_full = heart.image;
        heart_half = heart.image2;
        heart_blank = heart.image3;
        this.npc = new Entity(gp);
    }

    public void showMessage(String text) {

        message = text;
        messageOn = true;
    }

    public void draw(Graphics2D g2) {

        String text;
        int textLength;
        this.g2 = g2; 
        g2.setFont(arial_40);
        g2.setColor(Color.white);
        int x, y;

        //TITLE STATE
        if(gp.gameState == gp.titleState) {
            drawTitleScreen();
        }
        //PLAY STATE
        if(gp.gameState == gp.playState) {
                drawPlayerLife();
        }
        //PAUSE STATE
        if(gp.gameState == gp.pauseState) {
                drawPauseScreen();
                drawPlayerLife();
        }
        //DIALOGUE STATE
        if(gp.gameState == gp.dialogueState){
                drawPlayerLife();
                drawDialogueScreen();
        }
        //CHARACTER STATE
        if(gp.gameState == gp.characterState){
                drawCharacterScreen();
                drawInventory();
        }
        if(gp.gameState == gp.optionsState){
                drawOptionsScreen();
        }
        //GAME OVER STATE
        if(gp.gameState == gp.gameOverState){
                drawGameOverScreen();
        }
        //ENDING STATE
        if(gp.gameState == gp.endingState){
            drawEndingScreen();
        }

    }

    // UI
    public void drawPlayerLife() {

        int x = gp.tileSize/2;
        int y = gp.tileSize/2;
        int i = 0;

        //DRAW MAX LIFE
        while(i < gp.player.maxLife/2) {
            g2.drawImage(heart_blank, x, y, null);
            i++;
            x += gp.tileSize;
        }

        //  RESET
        x = gp.tileSize/2;
        y = gp.tileSize/2;
        i = 0;

        //  DRAW CURRENT LIFE
        while(i < gp.player.life) {
            g2.drawImage(heart_half, x, y, null);
            i++;
            if(i < gp.player.life) {
                    g2.drawImage(heart_full, x, y, null);
            }
            i++;
            x += gp.tileSize;
        }
    }
    public void drawTitleScreen(){
        
        //  TITLE
        g2.setFont(g2.getFont().deriveFont(Font.BOLD,96F));
        String text = "ADVENTURE";
        int x = getXforCenteredText(text);
        int y = gp.tileSize*4;
        g2.setColor(Color.white);
        g2.drawString(text, x, y);
        
        g2.setFont(g2.getFont().deriveFont(Font.BOLD,40F));
        String text2 = "Inpired by ryiSnow's RPG game";
        x = 85;
        y = gp.tileSize*5;
        g2.setColor(Color.white);
        g2.drawString(text2, x, y);
        
        //  MENU
        g2.setFont(g2.getFont().deriveFont(Font.BOLD,48F));
        
        text = "NEW GAME";
        x = getXforCenteredText(text);
        y += gp.tileSize*3;
        g2.drawString(text, x, y);
        if(commandNum == 0){
            g2.drawString(">", x-gp.tileSize, y);
        }
        
        text = "LOAD GAME";
        x = getXforCenteredText(text);
        y += gp.tileSize*1.3;
        g2.drawString(text, x, y);
        if(commandNum == 1){
            g2.drawString(">", x-gp.tileSize, y);
        }
        
        text = "QUIT";
        x = getXforCenteredText(text);
        y += gp.tileSize*1.3;
        g2.drawString(text, x, y);
        if(commandNum == 2){
            g2.drawString(">", x-gp.tileSize, y);
        }
    }
    public void drawPauseScreen() {

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN,90)); //  decrease '90' if you don't want the font to be too big
        String text = "PAUSED";
        int x;
        int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        x = gp.screenWidth/2 - length/2;

        int y = gp.screenHeight/2;

        g2.drawString(text, x, y);

    }
    public void drawDialogueScreen() {
        int x = gp.tileSize * 2;
        int y = gp.tileSize / 2;
        int width = gp.screenWidth - (gp.tileSize * 4);
        int height = gp.tileSize * 4;
        drawSubWindow(x, y, width, height);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 23F));
        x += gp.tileSize;
        y += gp.tileSize;

        for (String line : currentDialogue.split("\n")) {
            g2.drawString(line, x, y);
            y += 40;
        }
    }
    
    public void drawCharacterScreen(){
        //  FRAME
        final int frameX = gp.tileSize*1;
        final int frameY = gp.tileSize;
        final int frameWidth = gp.tileSize*5;
        final int frameHeight= gp.tileSize*5;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);
        
        //  TEXT
        g2.setColor(Color.white);
        g2.setFont(g2.getFont().deriveFont(20F));
        
        int textX = frameX + 20;
        int textY = frameY + gp.tileSize;
        final int lineHeight = 35;
        
        //  NAMES
        g2.drawString("DAMAGE", textX, textY);
        textY += lineHeight + 3;
        g2.drawString("HEALTH", textX, textY);
        textY += lineHeight + 14;
        g2.drawString("WEAPON", textX, textY);
        textY += lineHeight;
        
        //  STAT VALUES
        int tailX = (frameX + frameWidth) - 30;
        //  reset textY
        textY = frameY + gp.tileSize;
        String value; // even if int ang values, 'drawString' is a string so daswhy string tayue
        
        value = String.valueOf(gp.player.attack);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX - 30, textY);
        textY += lineHeight;
        value = String.valueOf(gp.player.life + " / " + gp.player.maxLife);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX - 30, textY);
        textY += lineHeight;
        
        g2.drawImage(gp.player.currentWeapon.down1, (tailX - gp.tileSize)+10, textY-16, null);
        textY += gp.tileSize;
    }
    public void drawInventory(){
        //  FRAME
        int frameX = gp.tileSize*9;
        int frameY = gp.tileSize;
        int frameWidth = gp.tileSize*6;
        int frameHeight = gp.tileSize*5;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);
        
        //  SLOTS||INVENTORY SPACE
        final int slotXstart = frameX + 20;
        final int slotYstart = frameY + 20;
        int slotX = slotXstart;
        int slotY = slotYstart;
        int slotSize = gp.tileSize + 3;
        
        
        //  DRAW PLAYER'S ITEMS
        for(int i = 0; i < gp.player.inventory.size(); i++){
        // Check if trash ba
        if (gp.player.inventory.get(i) instanceof OBJ_Trash) {
            // Draw the trash image
            g2.drawImage(gp.player.inventory.get(i).trash1, slotX, slotY, null);
        } else if (gp.player.inventory.get(i) instanceof Chicken){
            g2.drawImage(gp.player.inventory.get(i).chicken1, slotX, slotY, null);
        } else {
            // Draw other items
            g2.drawImage(gp.player.inventory.get(i).down1, slotX, slotY, null);
        }
        slotX += slotSize;
        
        if(i == 4 || i == 9 || i == 14){
            slotX = slotXstart;
            slotY += slotSize;
        }
    }
        
        //  CURSOR
        int cursorX = slotXstart + (slotSize * slotCol);
        int cursorY = slotYstart + (slotSize * slotRow);
        int cursorWidth = gp.tileSize;
        int cursorHeight = gp.tileSize;
        //  DRAW CURSOR
        g2.setColor(Color.white);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10, 10);
    }
    
    public void drawOptionsScreen(){
        g2.setColor(Color.white);
        g2.setFont(g2.getFont().deriveFont(32f));
        
        //SUB WINDOW
        int frameX = gp.tileSize*6;
        int frameY = gp.tileSize;
        int frameWidth = gp.tileSize*8;
        int frameHeight = gp.tileSize*10;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);
        
        switch(subState){
            case 0: options_top(frameX, frameY); break;
        }
    }
    public void options_top(int frameX, int frameY){
        
        int textX;
        int textY;
        
        //  TITLE
        String text = "Options";
        textX = getXforCenteredText(text);
        textY = frameY + gp.tileSize;
        g2.drawString(text, textX, textY);
        
        //  QUIT GAME
        textX = frameX + gp.tileSize;
        textY += gp.tileSize*2;
        g2.drawString("End Game", textX, textY);
        if(commandNum == 0){
            g2.drawString(">", textX-25, textY);
            if(gp.keyH.enterPressed == true){
                gp.gameState = gp.titleState;
            }
        }
        
        //  BACK
        textY += gp.tileSize*3;
        g2.drawString("Back", textX, textY);
        if(commandNum == 1){
            g2.drawString(">", textX-50, textY);
            if(gp.keyH.enterPressed == true){
                gp.gameState = gp.playState;
            }
        }
    }
    public void drawGameOverScreen(){
        
        g2.setColor(new Color(0,0,0,200));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
        
        int x, y;
        String text;
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 110f));
        
        text = "GAME OVER";
        // FONT SHADOW
        g2.setColor(Color.black);
        x = getXforCenteredText(text);
        y = gp.tileSize*4;
        g2.drawString(text, x, y);
        // MAIN
        g2.setColor(Color.white);
        g2.drawString(text, x-4, y-4);
        
        //  RETRY
        g2.setFont(g2.getFont().deriveFont(50f));
        text = "Retry";
        x = getXforCenteredText(text);
        y += gp.tileSize*4;
        g2.drawString(text, x, y);
        if(commandNum == 0){ //  DRAW THE CURSOR
            g2.drawString(">", x - 40, y);
        }
        
        //  QUIT
        text = "Quit";
        x = getXforCenteredText(text);
        y += 55;
        g2.drawString(text, x, y);
        if(commandNum == 1){ //  DRAW THE CURSOR
            g2.drawString(">", x - 35, y);
            if(gp.keyH.enterPressed == true){
                subState = 0;
                System.exit(0);
            }
        }
    }
    
    public void drawEndingScreen(){
        
        g2.setColor(new Color(0,0,0,200));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
        
        int x, y;
        String text;
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 50f));
        
        text = "WINNER WINNER";
        // FONT SHADOW
        g2.setColor(Color.black);
        x = getXforCenteredText(text);
        y = gp.tileSize*4;
        g2.drawString(text, x, y);
        // MAIN
        g2.setColor(Color.white);
        g2.drawString(text, x-4, y-4);
        
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 50f));
        
        text = "CHICKEN DINNER";
        // FONT SHADOW
        g2.setColor(Color.black);
        x = getXforCenteredText(text);
        y = gp.tileSize*6;
        g2.drawString(text, x, y);
        // MAIN
        g2.setColor(Color.white);
        g2.drawString(text, x-4, y-6);
        
        
        //  RETRY
        g2.setFont(g2.getFont().deriveFont(50f));
        text = "Restart";
        x = getXforCenteredText(text);
        y += gp.tileSize*4;
        g2.drawString(text, x, y);
        if(commandNum == 0){ //  DRAW THE CURSOR
            g2.drawString(">", x - 40, y);
        }
        
        //  QUIT
        text = "Quit";
        x = getXforCenteredText(text);
        y += 55;
        g2.drawString(text, x, y);
        if(commandNum == 1){ //  DRAW THE CURSOR
            g2.drawString(">", x - 35, y);
            if(gp.keyH.enterPressed == true){
                subState = 0;
                System.exit(0);
            }
        }
    }
    
    public void drawSubWindow(int x, int y, int width, int height) {
        Color c = new Color(0, 0, 0, 200);
        g2.setColor(c);
        g2.fillRoundRect(x, y, width, height, 35, 35);

        c = new Color(255, 255, 255);
        g2.setColor(c);
        g2.setStroke(new BasicStroke(5));
        g2.drawRoundRect(x + 5, y + 5, width - 10, height - 10, 25, 25);
    }
    
    // FORMAT
    public int getXforCenteredText(String text) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth / 2 - length / 2;
        return x;
    }
    
    public int getXforAlignToRightText(String text, int tailX){
        int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = tailX - length;
        return x;
    }
    
}

    