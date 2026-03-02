/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Data;

import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author dkent
 */
public class DataStorage implements Serializable{
    
    //  PLAYER STATS
    int maxLife;
    int life;
    
    //  PLAYER INVENTORY
    ArrayList<String> itemNames = new ArrayList<>();
    ArrayList<Integer> itemAmount = new ArrayList<>();
    
}
