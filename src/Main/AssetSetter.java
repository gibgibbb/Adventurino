 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Entity.NPC_Lumber;
import Entity.NPC_OldMan;
import Entity.NPC_Shark;
import Monster.DirtSlime;
import Monster.SlimeKing;
import Object.Chicken;
import Object.Door;
import Object.OBJ_Trash;
//import Oject.Chest;
//import Oject.Door;
//import Oject.Key;

/**
 *
 * @author dkent
 */
public class AssetSetter {
    
    GamePanel gp;
    
    public AssetSetter(GamePanel gp){
        this.gp = gp;    
    }
    
    public void setNPC(){
        gp.npc[0] = new NPC_Shark(gp);
        gp.npc[0].worldX = gp.tileSize*33;
        gp.npc[0].worldY = gp.tileSize*11;
        
        gp.npc[1] = new NPC_OldMan(gp);
        gp.npc[1].worldX = gp.tileSize*36;
        gp.npc[1].worldY = gp.tileSize*26;
        
        gp.npc[3] = new NPC_Lumber(gp);
        gp.npc[3].worldX = gp.tileSize*18;
        gp.npc[3].worldY = gp.tileSize*42;
        
    }
    
    public void setObject(){
        
        gp.obj[0] = new OBJ_Trash(gp);
        gp.obj[0].worldX = 44 * gp.tileSize;
        gp.obj[0].worldY = 7 * gp.tileSize;
        
        gp.obj[1] = new OBJ_Trash(gp);
        gp.obj[1].worldX = 25 * gp.tileSize;
        gp.obj[1].worldY = 7 * gp.tileSize;
        
        gp.obj[2] = new OBJ_Trash(gp);
        gp.obj[2].worldX = 37 * gp.tileSize;
        gp.obj[2].worldY = 8 * gp.tileSize;
        
        gp.obj[3] = new Chicken(gp);
        gp.obj[3].worldX = 14 * gp.tileSize;
        gp.obj[3].worldY = 10 * gp.tileSize;
        
        gp.obj[4] = new Door(gp);
        gp.obj[4].worldX = 12 * gp.tileSize;
        gp.obj[4].worldY = 10 * gp.tileSize;
    }
    
    public void setMonster(){
        
        gp.monster[0] = new DirtSlime(gp);
        gp.monster[0].worldX = gp.tileSize * 30;
        gp.monster[0].worldY = gp.tileSize * 22;

        gp.monster[1] = new DirtSlime(gp);
        gp.monster[1].worldX = gp.tileSize * 37;
        gp.monster[1].worldY = gp.tileSize * 26;
        
        gp.monster[2] = new DirtSlime(gp);
        gp.monster[2].worldX = gp.tileSize * 34;
        gp.monster[2].worldY = gp.tileSize * 28;
        
        gp.monster[3] = new SlimeKing(gp);
        gp.monster[3].worldX = gp.tileSize * 12;
        gp.monster[3].worldY = gp.tileSize * 25;
    }
}