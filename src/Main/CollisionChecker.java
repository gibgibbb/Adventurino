/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Entity.Entity;
import java.awt.Rectangle;

/**
 *
 * @author dkent
 */
public class CollisionChecker {

    GamePanel gp;

    public CollisionChecker(GamePanel gp) {
        this.gp = gp;
    }

    //  we first want to know the worldX & worldY of the entity's hitBox not the tileSize
    public void checkTile(Entity entity) {

        //  based on these kay we can get the col and row of the hitbox
        int entityLeftWorldX = entity.worldX + entity.hitBox.x;
        int entityRightWorldX = entity.worldX + entity.hitBox.x + entity.hitBox.width;
        int entityTopWorldY = entity.worldY + entity.hitBox.y;
        int entityBottomWorldY = entity.worldY + entity.hitBox.y + entity.hitBox.height;
        int entityLeftCol = entityLeftWorldX / gp.tileSize;
        int entityRightCol = entityRightWorldX / gp.tileSize;
        int entityTopRow = entityTopWorldY / gp.tileSize;
        int entityBottomRow = entityBottomWorldY / gp.tileSize;

        int tileNum1, tileNum2;

        switch (entity.direction) {
            case "up":
                entityTopRow = (entityTopWorldY - entity.speed) / gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true) {
                    entity.collisionOn = true;
                }
                break;
            case "down":
                entityBottomRow = (entityBottomWorldY + entity.speed) / gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true) {
                    entity.collisionOn = true;
                }
                break;
            case "left":
                entityLeftCol = (entityLeftWorldX - entity.speed) / gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true) {
                    entity.collisionOn = true;
                }
                break;
            case "right":
                entityRightCol = (entityRightWorldX + entity.speed) / gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true) {
                    entity.collisionOn = true;
                }
                break;
        }
    }

    //  check to see if the entity is a player or an object
    
    public int checkObject(Entity player, Entity[] objects) {
    int index = -1; // Initialize with an invalid index

    for (int i = 0; i < objects.length; i++) {
        // Check if the object existss
        if (objects[i] != null) {
            // Create rectangles representing the player and object hitboxes
            Rectangle playerHitBox = new Rectangle(player.worldX + player.hitBox.x, player.worldY + player.hitBox.y, player.hitBox.width, player.hitBox.height);
            Rectangle objectHitBox = new Rectangle(objects[i].worldX + objects[i].hitBox.x, objects[i].worldY + objects[i].hitBox.y, objects[i].hitBox.width, objects[i].hitBox.height);

            // Adjust player hitbox based on direction
            switch (player.direction) {
                case "up":
                    playerHitBox.y -= player.speed;
                    break;
                case "down":
                    playerHitBox.y += player.speed;
                    break;
                case "left":
                    playerHitBox.x -= player.speed;
                    break;
                case "right":
                    playerHitBox.x += player.speed;
                    break;
            }

            // Check for intersection between player and object hitboxes
            if (playerHitBox.intersects(objectHitBox)) {
                // If collision detected and object is collidable, set collision flag for the player
                if (objects[i].collision) {
                    player.collisionOn = true;
                }
                // Store the index of the object for potential interaction
                index = i;
                // Exit loop since interaction with one object is sufficient
                break;
            }
        }
    }
    return index;
}

    //NPC or monster collision
    public int checkEntity(Entity entity, Entity[] target) {

        int index = 999;

        for (int i = 0; i < target.length; i++) {

            if (target[i] != null) {
                //  Get entity's hit box area position
                entity.hitBox.x = entity.worldX + entity.hitBox.x;
                entity.hitBox.y = entity.worldY + entity.hitBox.y;

                //  Get the object's solid area position
                target[i].hitBox.x = target[i].worldX + target[i].hitBox.x;
                target[i].hitBox.y = target[i].worldY + target[i].hitBox.y;

                switch (entity.direction) {
                    case "up" -> {
                        entity.hitBox.y -= entity.speed;
                        break;
                    }
                    case "down" -> {
                        entity.hitBox.y += entity.speed;
                        break;
                    }
                    case "left" -> {
                        entity.hitBox.x -= entity.speed;
                        break;
                    }
                    case "right" -> {
                        entity.hitBox.x += entity.speed;
                        break;
                    }
                }

                if (entity.hitBox.intersects(target[i].hitBox)) {
                    if (target[i] != entity) {
                        entity.collisionOn = true;
                        index = i;
                    }
                }

                //  reset the values
                entity.hitBox.x = entity.solidAreaDefaultX;
                entity.hitBox.y = entity.solidAreaDefaultY;
                target[i].hitBox.x = target[i].solidAreaDefaultX;
                target[i].hitBox.y = target[i].solidAreaDefaultY;
            }
        }

        return index;
    }

    public boolean checkPlayer(Entity entity) {

        boolean contactPlayer = false;

        entity.hitBox.x = entity.worldX + entity.hitBox.x;
        entity.hitBox.y = entity.worldY + entity.hitBox.y;

        //  Get the object's solid area position
        gp.player.hitBox.x = gp.player.worldX + gp.player.hitBox.x;
        gp.player.hitBox.y = gp.player.worldY + gp.player.hitBox.y;

        switch (entity.direction) {
            case "up" -> {
                entity.hitBox.y -= entity.speed;
                break;
            }
            case "down" -> {
                entity.hitBox.y += entity.speed;
                break;
            }
            case "left" -> {
                entity.hitBox.x -= entity.speed;
                break;
            }
            case "right" -> {
                entity.hitBox.x += entity.speed;
                break;
            }
        }

        if (entity.hitBox.intersects(gp.player.hitBox)) {
            if (gp.player != entity) {
                entity.collisionOn = true;
                contactPlayer = true;
            }
        }

        //  reset the values
        entity.hitBox.x = entity.solidAreaDefaultX;
        entity.hitBox.y = entity.solidAreaDefaultY;
        gp.player.hitBox.x = gp.player.solidAreaDefaultX;
        gp.player.hitBox.y = gp.player.solidAreaDefaultY;

        return contactPlayer;
    }
    
}
