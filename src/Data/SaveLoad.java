/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Data;

import Entity.Entity;
import Object.Key;
import Main.GamePanel;
import java.io.File;
import java.io.FileInputStream; //
import java.io.FileOutputStream;
import java.io.ObjectInputStream;  //
import java.io.ObjectOutputStream; 

/**
 *
 * @author dkent
 */
public class SaveLoad {
    
    GamePanel gp;
    
    public SaveLoad(GamePanel gp){
        this.gp = gp;
    }
    public Entity getObject(String itemName){
        
        Entity obj = null;
        
        if(itemName == "Key"){
            obj = new Key(gp);
        }
        
        return obj;
    }
    
    public void save(){
        
        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("save.dat")));
            
            DataStorage ds = new DataStorage();
            
            //  PLAYER STATS
            ds.maxLife = gp.player.maxLife;
            ds.life = gp.player.life;
            
//            //  PLAYER INVENTORY
//            for(int i = 0; i < gp.player.inventory.size(); i++){
//                ds.itemNames.add(gp.player.inventory.get(i).name);
//                ds.itemAmount.add(gp.player.inventory.get(i).amount);
//            }
            
            
            //  WRITE THE DATASTORAGE OBJECT
            oos.writeObject(ds);
            
        }catch (Exception e){
            System.out.println("Save Exception!");
        }
    }
    
    public void load(){
        
        try{
            
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("save.dat")));
            
            //  READ THE DATASTORAGE OBJECT
            DataStorage ds = (DataStorage)ois.readObject();
            
            //  PLAYER STATS
            gp.player.maxLife = ds.maxLife;
            gp.player.life = ds.life;
            
            //  PLAYER INVENTORY
            //gp.player.inventory.clear();
//            for(int i = 0; i < ds.itemNames.size(); i++){
//                gp.player.inventory.add(getObject(ds.itemNames.get(i)));
//                gp.player.inventory.get(i).amount = ds.itemAmount.get(i);
//            }
            
        }catch(Exception e){
            
        }
        
    }
    
}
