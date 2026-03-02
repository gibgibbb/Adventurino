/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import java.awt.Rectangle;

/**
 *
 * @author dkent
 */
public class EventHandler {

    GamePanel gp;
    EventRect eventRect[][];

    int previousEventX, previousEventY;
    boolean canTouchEvent = true;

    public EventHandler(GamePanel gp) {
        this.gp = gp;

        eventRect = new EventRect[gp.maxWorldCol][gp.maxWorldRow];

        int col = 0;
        int row = 0;
        while (col < gp.maxWorldCol && row < gp.maxWorldRow) {

            eventRect[col][row] = new EventRect();
            eventRect[col][row].x = 23;
            eventRect[col][row].y = 23;
            eventRect[col][row].width = 2;
            eventRect[col][row].height = 2;
            eventRect[col][row].eventRectDefaultX = eventRect[col][row].x;
            eventRect[col][row].eventRectDefaultY = eventRect[col][row].y;

            col++;
            if (col == gp.maxWorldCol) {
                col = 0;
                row++;
            }
        }

    }

    public void checkEvent() {

        //  Check if the player character is more than 1 tile away from the last event
        int xDistance = Math.abs(gp.player.worldX - previousEventX);
        int yDistance = Math.abs(gp.player.worldY - previousEventY);
        int distance = Math.max(xDistance, yDistance); // gets the greater value
        if (distance > gp.tileSize) {
            canTouchEvent = true;  //  event can be triggered again since we are 1 tile away
        }

        if (canTouchEvent == true) {

            if (hit(29, 12, "up") == true) {
                healingPool(29, 12, gp.dialogueState);
            }

            if (hit(14, 10, "any") == true) {
                endingScene(14, 10, gp.dialogueState);
            }
        }
    }

    public boolean hit(int col, int row, String reqDirection) {
        boolean hit = false;
        gp.player.hitBox.x = gp.player.worldX + gp.player.hitBox.x;
        gp.player.hitBox.y = gp.player.worldY + gp.player.hitBox.y;
        eventRect[col][row].x = col * gp.tileSize + eventRect[col][row].x;
        eventRect[col][row].y = row * gp.tileSize + eventRect[col][row].y;

        if (gp.player.hitBox.intersects(eventRect[col][row]) && eventRect[col][row].eventDone == false) {
            if (gp.player.direction.contentEquals(reqDirection) || reqDirection.contentEquals("any")) { //  change "any" if you want the player to only trigger the event if faces a certain direction
                hit = true;
                //  we record the characters x and y once he triggers the event
                previousEventX = gp.player.worldX;
                previousEventY = gp.player.worldY;
            }
        }

        gp.player.hitBox.x = gp.player.solidAreaDefaultX;
        gp.player.hitBox.y = gp.player.solidAreaDefaultY;
        eventRect[col][row].x = eventRect[col][row].eventRectDefaultX;
        eventRect[col][row].y = eventRect[col][row].eventRectDefaultY;

        return hit;
    }

    public void healingPool(int col, int row, int gameState) {
        if (gp.keyH.eventPressed == true) {
            gp.gameState = gameState;
            if (gp.player.life == gp.player.maxLife) {
                gp.ui.currentDialogue = "You're already full health";
            } else if (gp.player.life < gp.player.maxLife) {
                gp.ui.currentDialogue = "You drank the water.\nYou feel rejuvenated +1 HEALTH\n\nYour progress has been saved";
                gp.player.life = gp.player.life += 1; //  you can change this to gp.player.maxLife para instant full health recovery    
            }
            gp.saveLoad.save();  // everytime mu heal kay i save ang game
            canTouchEvent = false;  //  had to place this otherwise the event would trigger a lot despite moving just a pixel away, esp na gi "any" ang direction requirement
            gp.keyH.eventPressed = false;
        }
    }

    public void endingScene(int col, int row, int gameState) {
        if (gp.player.worldX / gp.tileSize == col && gp.player.worldY / gp.tileSize == row) {
            gp.gameState = gameState;
            gp.ui.currentDialogue = "WINNER WINNER PEPITO DINNER";
            gp.csManager.sceneNum = gp.csManager.ending;
            canTouchEvent = false;

            if (gp.keyH.enterPressed == true) {
                System.exit(0);
            }
        }
    }
}
