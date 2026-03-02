/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import Object.Key;
import Object.Sword;
import Main.GamePanel;
import Main.KeyboardHandler;
import Main.UtilityTool;
import Object.OBJ_Trash;
import java.awt.AlphaComposite;
//import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;

/**
 *
 * @author dkent
 */
public class Player extends Entity {

    GamePanel gp;
    KeyboardHandler keyH;
    public final int screenX;
    public final int screenY;
    public int hasKey = 0; //  can remove this if not necessary sa game
    public int hasTrash = 0;
    public int hasChicken = 0;
    public ArrayList<Entity> inventory = new ArrayList<>();
    public final int maxInventorySize = 20;

    public Player(GamePanel gp, KeyboardHandler keyH) {

        super(gp);
        this.gp = gp;
        this.keyH = keyH;

        screenX = gp.screenWidth / 2 - (gp.tileSize / 2);
        screenY = gp.screenHeight / 2 - (gp.tileSize / 2);

        hitBox = new Rectangle(8, 16, 24, 24);
        solidAreaDefaultX = 8; //  solidArea is basically hitBox and '8' is x; You can change it to hitBox.x = 8 and remove 8 from the parameters;
        solidAreaDefaultY = 16; //  just the same from above but this time y and '16'
        //  I just named it solidArea para naay difference sa hitBox og sa entity og object

        attackArea.width = 36;
        attackArea.height = 36;

        setDefaultValues();
        getPlayerImage();
        setItems();
        getPlayerAttackImage();
    }

    public void setDefaultValues() {
        //  player's default position upon running the code
        worldX = gp.tileSize * 29;
        worldY = gp.tileSize * 13;
        speed = 6;  //  charac speed
        direction = "down"; //  initial direction the sprite will face upon compiling

        //  PLAYER STATUS
        maxLife = 6;
        life = maxLife;
        strength = 1; //  more strength = more dmg
        currentWeapon = new Sword(gp);
        attack = getAttack(); //  strength * weapon attackValue
    }

    public void setDefaultPositions() {

        worldX = gp.tileSize * 29;
        worldY = gp.tileSize * 13;
        direction = "down";
    }

    public void restoreLife() {
        life = maxLife;
        invincible = false;
    }

    public void setItems() {

        inventory.clear();
        inventory.add(currentWeapon);
        if (hasTrash > 0) {
            inventory.add(new OBJ_Trash(gp));
        }
    }

    public int getAttack() {
        return attack = strength * currentWeapon.attackValue;
    }

    public void getPlayerImage() {

        up1 = setup("boy_up_1", gp.tileSize, gp.tileSize);
        up2 = setup("boy_up_2", gp.tileSize, gp.tileSize);
        down1 = setup("boy_down_1", gp.tileSize, gp.tileSize);
        down2 = setup("boy_down_2", gp.tileSize, gp.tileSize);
        left1 = setup("boy_left_1", gp.tileSize, gp.tileSize);
        left2 = setup("boy_left_2", gp.tileSize, gp.tileSize);
        right1 = setup("boy_right_1", gp.tileSize, gp.tileSize);
        right2 = setup("boy_right_2", gp.tileSize, gp.tileSize);
    }

    public void getPlayerAttackImage() {

        attackUp1 = setup("boy_attack_up_1", gp.tileSize, gp.tileSize * 2);
        attackUp2 = setup("boy_attack_up_2", gp.tileSize, gp.tileSize * 2);
        attackDown1 = setup("boy_attack_down_1", gp.tileSize, gp.tileSize * 2);
        attackDown2 = setup("boy_attack_down_2", gp.tileSize, gp.tileSize * 2);
        attackLeft1 = setup("boy_attack_left_1", gp.tileSize, gp.tileSize);
        attackLeft2 = setup("boy_attack_left_2", gp.tileSize, gp.tileSize);
        attackRight1 = setup("boy_attack_right_1", gp.tileSize, gp.tileSize);
        attackRight2 = setup("boy_attack_right_2", gp.tileSize, gp.tileSize);
    }

    @Override
    public BufferedImage setup(String imageName, int width, int height) {

        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;

        try {
            image = ImageIO.read(getClass().getResourceAsStream("/player/" + imageName + ".png"));
            image = uTool.scaleImage(image, width, height);

        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;

    }

    @Override
    public void update() {

        //  this outer if-statement is used para mu move ra or mu "animate" ang character
        //  everytime mu press kag key and mu remain stationary / no changes siya if no key pressed
        if (attacking == true) {
            attacking();
        } else if (keyH.upPressed == true || keyH.downPressed == true
                || keyH.leftPressed == true || keyH.rightPressed == true) {

            //  we are checking for the direction
            if (keyH.upPressed == true) {
                direction = "up";
            } else if (keyH.downPressed == true) {
                direction = "down";
            } else if (keyH.leftPressed == true) {
                direction = "left";
            } else if (keyH.rightPressed) {
                direction = "right";
            }

            //  checks if the player has hit a tile 
            collisionOn = false;
            gp.checker.checkTile(this);

            //  check object collision
            int objIndex = gp.checker.checkObject(this, gp.obj);
            if (objIndex != -1 && objIndex < gp.obj.length && gp.obj[objIndex].hitBox.intersects(this.hitBox)) {
                pickUpObject(objIndex);
            }

            //check NPC collision
            int npcIndex = gp.checker.checkEntity(this, gp.npc);
            interactNPC(npcIndex);

            // check slime collision
            int monsterIndex = gp.checker.checkEntity(this, gp.monster);
            if (monsterIndex != -1 && monsterIndex < gp.monster.length && gp.monster[monsterIndex].hitBox.intersects(this.hitBox)) {
                contactMonster(monsterIndex);
            }

            //  CHECK EVENT
            gp.eHandler.checkEvent();
            gp.keyH.enterPressed = false;

            if (collisionOn == false) {
                switch (direction) {
                    case "up":
                        worldY -= speed;
                        break;
                    case "down":
                        worldY += speed;
                        break;
                    case "left":
                        worldX -= speed;
                        break;
                    case "right":
                        worldX += speed;
                        break;
                }
            }

            //  this is used for the frequency na mu move/"animate" ang character sprite
            //  lesser number == fast ang move/annimation sa character sprite and vice versa if higher number
            spriteCounter++;
            if (spriteCounter > 13) {
                if (spriteNum == 1) {
                    spriteNum = 2;
                } else if (spriteNum == 2) {
                    spriteNum = 1;
                }
                spriteCounter = 0;
            }
        }

        //invinsibol
        if (invincible == true) {
            invincibleCtr++;
            if (invincibleCtr > 60) {
                invincible = false;
                invincibleCtr = 0;
            }
        }

        if (life <= 0) {
            gp.gameState = gp.gameOverState;
        }
      
    }

    public void attacking() {
        spriteCounter++;

        if (spriteCounter <= 5) {
            spriteNum = 1;
        }

        if (spriteCounter > 5 && spriteCounter <= 25) {

            spriteNum = 2;
            // save the curr worldX, worldY, hitbox
            int currentWorldX = worldX;
            int currentWorldY = worldY;
            int solidAreaWidth = hitBox.width;
            int solidAreaHeight = hitBox.height;

            switch (direction) {
                case "up":
                    worldY -= attackArea.height;
                    break;
                case "down":
                    worldY += attackArea.height;
                    break;
                case "left":
                    worldX -= attackArea.width;
                    break;
                case "right":
                    worldX += attackArea.height;
                    break;
            }

            hitBox.width = attackArea.width;
            hitBox.height = attackArea.height;

            int monsterIndex = gp.checker.checkEntity(this, gp.monster);
            damageMonster(monsterIndex);

            worldX = currentWorldX;
            worldY = currentWorldY;
            hitBox.width = solidAreaWidth;
            hitBox.height = solidAreaHeight;
        }

        if (spriteCounter > 25) {
            spriteNum = 1;
            spriteCounter = 0;
            attacking = false;
        }

        if (invincible == true) {
            invincibleCtr++;
            if (invincibleCtr > 40) {
                invincible = false;
                invincibleCtr = 0;
            }
        }
    }

    public void pickUpObject(int i) {
        if (i != 999 && gp.obj[i] != null) { // check if not nol
            String objectName = gp.obj[i].name;

            switch (objectName) {
                case "trash":
                    if (inventory.size() < 20) { // 20 max size diba?
                        inventory.add(gp.obj[i]);
                        hasTrash++;
                        gp.incrementTrashCounter();
                        gp.obj[i] = null;
                    } else {
                        System.out.println("Inv full");
                    }
                    break;
                // add code incase naay lain object ma pickup pero nah
                 case "chimken":
                    if (inventory.size() < 20) { // 20 max size diba?
                        inventory.add(gp.obj[i]);
                        hasChicken++;
                        gp.obj[i] = null;
                    } else {
                        System.out.println("Inv full");
                    }
                    break;
            }
            if(hasChicken == 1){
                gp.gameState = gp.endingState;
            }
        }
    }

    public void interactNPC(int i) {
        if (gp.keyH.enterPressed == true) {
            if (i != 999) {
                gp.gameState = gp.dialogueState;
                gp.npc[i].speak();
            } else {
                attacking = true;
            }
        }
        gp.keyH.enterPressed = false;
    }

    public void contactMonster(int monsterIndex) {

        if (monsterIndex != 99) {
            if (invincible == false) {
                life -= 1;
                invincible = true;
            }
        }
    }

    public void damageMonster(int i) {
        if (i != 999) {
            if (gp.monster[i].invincible == false) {
                gp.monster[i].life -= 1;
                gp.monster[i].invincible = true;
                if (gp.monster[i].life <= 0) {
                    String monsterType = gp.monster[i].monType;
                    gp.monster[i] = null;

                    switch (monsterType) {
                        case "dirtSlime":
                            gp.incrementSlimeCounter();
                            break;
                        case "slimeKing":
                            System.out.println("Slime King defeated!");
                            gp.slimeKingKilled();
                            break;
                    }
                }
            }
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        BufferedImage image = null;
        int tempScreenX = screenX;
        int tempScreenY = screenY;

        if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX
                && worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
                && worldY + gp.tileSize > gp.player.worldY - gp.player.screenY
                && worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {
            switch (direction) {
                case "up":
                    if (attacking == false) {
                        image = (spriteNum == 1) ? up1 : up2;
                    } else {
                        tempScreenY = screenY - gp.tileSize;
                        image = (spriteNum == 1) ? attackUp1 : attackUp2;
                    }
                    break;
                case "down":
                    if (attacking == false) {
                        image = (spriteNum == 1) ? down1 : down2;
                    } else {
                        image = (spriteNum == 1) ? attackDown1 : attackDown2;
                    }
                    break;
                case "left":
                    if (attacking == false) {
                        image = (spriteNum == 1) ? left1 : left2;
                    } else {
                        image = (spriteNum == 1) ? attackLeft1 : attackLeft2;
                    }
                    break;
                case "right":
                    if (attacking == false) {
                        image = (spriteNum == 1) ? right1 : right2;
                    } else {
                        image = (spriteNum == 1) ? attackRight1 : attackRight2;
                    }
                    break;
            }
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, invincible ? 0.4f : 1f));
            g2.drawImage(image, tempScreenX, tempScreenY, null);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
        }
    }
    
    public void draw2(Graphics2D g2) {
        super.draw(g2);
    }
}
