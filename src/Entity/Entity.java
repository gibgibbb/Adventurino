/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import Main.GamePanel;
import Main.UtilityTool;
import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 *
 * @author dkent
 */
//  This is the super class where variables will be used for
//  NPC'S, MONSTERS, PLAYER
public class Entity {

    public GamePanel gp;

    public BufferedImage up1, up2, up3, up4, up5, up6, down1, down2, down3, down4, down5, down6, left1, left2, left3, left4, left5, left6, right1, right2, right3, right4, right5, right6, lumby;
    public BufferedImage attackUp1, attackUp2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1, attackRight2;
    public BufferedImage image, image2, image3, trash1, chicken1, door1;
    public String slimeMovement = "right"; //  for slime animation
    public boolean collision = false;
    protected UtilityTool uTool = new UtilityTool();
    public Rectangle hitBox = new Rectangle(0, 0, 48, 48);
    public Rectangle attackArea = new Rectangle(0, 0, 0, 0);
    public int solidAreaDefaultX, solidAreaDefaultY;
    public String dialogues[] = new String[15];

    //  STATES
    public int worldX, worldY;
    public int speed;
    public String direction = "down";
    public int spriteNum = 1;
    int dialogueIndex = 0;
    public boolean collisionOn = false;
    public boolean invincible = false;
    public boolean attacking = false;

    //  COUNTER
    public int spriteCounter = 0;
    public int invincibleCtr = 0;
    public int actionLockCounter = 0;

    //  CHARACTER ATTRIBUTES
    public String name;
    public int maxLife;
    public int life;
    public int attack;
    public int strength;
    public Entity currentWeapon;
    public int type; // 0 = player, 1 = npc, 2 = monster
    public String monType;

    //ITEM ATTRIBUTES
    public int attackValue;

    public Entity(GamePanel gp) {
        this.gp = gp;
    }

    public void setAction() {/*  No worries if empty since if the subclass has the same method, it takes priority  */
    }

    public void speak() {
        if (dialogues[dialogueIndex] == null) {
            dialogueIndex = 0;
        }
        gp.ui.currentDialogue = dialogues[dialogueIndex];
        dialogueIndex++;
    }

    public void update() {
        setAction();

        collisionOn = false;
        gp.checker.checkTile(this); //gonna pass NPC_shark class
        gp.checker.checkEntity(this, gp.npc);
        gp.checker.checkEntity(this, gp.monster);
        boolean contactPlayer = gp.checker.checkPlayer(this);

        if (this.type == 2 && contactPlayer == true) {
            if (gp.player.invincible == false) {
                //gib damage
                gp.player.life -= 1;
                gp.player.invincible = true;
            }
        }

        if (invincible == true) {
            invincibleCtr++;
            if (invincibleCtr > 40) { // Adjust the threshold as needed
                invincible = false;
                invincibleCtr = 0; // Reset the invincibility counter
            }
        }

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

    public void draw(Graphics2D g2) {
        BufferedImage image = null;
        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX
                && worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
                && worldY + gp.tileSize > gp.player.worldY - gp.player.screenY
                && worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

            switch (direction) {
                case "up":
                    if (spriteNum == 1) {
                        image = up1;
                    }
                    if (spriteNum == 2) {
                        image = up2;
                    }
                    break;
                case "down":
                    if (spriteNum == 1) {
                        image = down1;
                    }
                    if (spriteNum == 2) {
                        image = down2;
                    }
                    break;
                case "left":
                    if (spriteNum == 1) {
                        image = left1;
                    }
                    if (spriteNum == 2) {
                        image = left2;
                    }
                    break;
                case "right":
                    if (spriteNum == 1) {
                        image = right1;
                    }
                    if (spriteNum == 2) {
                        image = right2;
                    }
                    break;
            }

            g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
        }
    }

    //  MONSTER RENDERING
    public void drawSlime(Graphics2D g2) {
        BufferedImage image = null;
        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX
                && worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
                && worldY + gp.tileSize > gp.player.worldY - gp.player.screenY
                && worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

            switch (slimeMovement) {
                case "up" -> {
                    switch (spriteNum) {
                        case 1 ->
                            image = up1;
                        case 2 ->
                            image = up2;
                        case 3 ->
                            image = up3;
                        case 4 ->
                            image = up4;
                        case 5 ->
                            image = up5;
                        case 6 ->
                            image = up6;
                        default -> {
                        } // Handle other cases if needed
                    }
                    break;
                }
                case "down" -> {
                    switch (spriteNum) {
                        case 1 ->
                            image = down1;
                        case 2 ->
                            image = down2;
                        case 3 ->
                            image = down3;
                        case 4 ->
                            image = down4;
                        case 5 ->
                            image = down5;
                        case 6 ->
                            image = down6;
                        default -> {
                        }
                    }
                    break;
                }
                case "left" -> {
                    switch (spriteNum) {
                        case 1 ->
                            image = left1;
                        case 2 ->
                            image = left2;
                        case 3 ->
                            image = left3;
                        case 4 ->
                            image = left4;
                        case 5 ->
                            image = left5;
                        case 6 ->
                            image = left6;
                        default -> {
                        }
                    }
                    break;
                }
                case "right" -> {
                    switch (spriteNum) {
                        case 1 ->
                            image = right1;
                        case 2 ->
                            image = right2;
                        case 3 ->
                            image = right3;
                        case 4 ->
                            image = right4;
                        case 5 ->
                            image = right5;
                        case 6 ->
                            image = right6;
                        default -> {
                        }
                    }
                    break;
                }
            }
            spriteCounter++;
            int animationSpeed = 14;
            /*not more than 15 or else it's a mess. 14 is the lowest speed */
            if (spriteCounter >= animationSpeed) {
                spriteCounter = 0;
                spriteNum = (spriteNum % 6) + 1;
                /* 1 to 6 anim png */
            }

            if (invincible == true) {
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f));
            }

            g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);

        }
    }

    public void drawSlimeKing(Graphics2D g2) {
        BufferedImage image = null;
        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX
                && worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
                && worldY + gp.tileSize > gp.player.worldY - gp.player.screenY
                && worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

            switch (slimeMovement) {
                case "up" -> {
                    switch (spriteNum) {
                        case 1 ->
                            image = up1;
                        case 2 ->
                            image = up2;
                        case 3 ->
                            image = up3;
                        case 4 ->
                            image = up4;
                        case 5 ->
                            image = up5;
                        case 6 ->
                            image = up6;
                        default -> {
                        } // Handle other cases if needed
                    }
                    break;
                }
                case "down" -> {
                    switch (spriteNum) {
                        case 1 ->
                            image = down1;
                        case 2 ->
                            image = down2;
                        case 3 ->
                            image = down3;
                        case 4 ->
                            image = down4;
                        case 5 ->
                            image = down5;
                        case 6 ->
                            image = down6;
                        default -> {
                        }
                    }
                    break;
                }
                case "left" -> {
                    switch (spriteNum) {
                        case 1 ->
                            image = left1;
                        case 2 ->
                            image = left2;
                        case 3 ->
                            image = left3;
                        case 4 ->
                            image = left4;
                        case 5 ->
                            image = left5;
                        case 6 ->
                            image = left6;
                        default -> {
                        }
                    }
                    break;
                }
                case "right" -> {
                    switch (spriteNum) {
                        case 1 ->
                            image = right1;
                        case 2 ->
                            image = right2;
                        case 3 ->
                            image = right3;
                        case 4 ->
                            image = right4;
                        case 5 ->
                            image = right5;
                        case 6 ->
                            image = right6;
                        default -> {
                        }
                    }
                    break;
                }
            }
            spriteCounter++;
            int animationSpeed = 14;
            /*not more than 15 or else it's a mess. 14 is the lowest speed */
            if (spriteCounter >= animationSpeed) {
                spriteCounter = 0;
                spriteNum = (spriteNum % 6) + 1;
                /* 1 to 6 anim png */
            }

            int enlargedSize = gp.tileSize * 2;

            if (invincible == true) {
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f));
            }

            g2.drawImage(image, screenX, screenY, enlargedSize, enlargedSize, null);

        }
    }

    public void drawTrash(Graphics2D g2) {
        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        g2.drawImage(trash1, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }

    public void drawChicken(Graphics2D g2) {
        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        g2.drawImage(chicken1, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }

    public void drawDoor(Graphics2D g2) {
        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        g2.drawImage(door1, screenX, screenY, gp.tileSize, gp.tileSize, null);
        if (gp.player.hasKey == 3) {
            collision = false;
        }
    }

    public BufferedImage setup(String imagePath, int width, int height) {

        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;

        try {
            image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
            image = uTool.scaleImage(image, width, height);

        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;
    }
}
