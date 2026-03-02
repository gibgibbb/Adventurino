/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tile;

import Main.GamePanel;
import Main.UtilityTool;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;

/**
 *
 * @author dkent
 */
public class TileManager {
    
    GamePanel gp;
    public Tile[] tile;
    public int mapTileNum[][];
    
    public TileManager(GamePanel gp){
        this.gp = gp;
        
        tile = new Tile[50];
        mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];
        
        getTileImage();
        loadMap("/maps/worldV2.txt");
        //  Reason for having a String parameter/argument kay para if ever mugamit nata og different map, di nata mag
        //  sige og balik2 og gamit or balik2 og copy paste sa "InputStream" and "BufferedReader" lines sa loadMap method
        
    }
    
    public void getTileImage(){ //  get's the image and then stores it into the array
    
        //  getting the background
        //new shit map
        setup(0, "earth", false);
        setup(1, "floor01", false);
        setup(2, "grass00", false);
        setup(3, "grass01", false);
        setup(4, "hut", true);
        setup(5, "road00", false);
        setup(6, "road01", false);
        setup(7, "road02", false);
        setup(8, "road03", false);
        setup(9, "road04", false);
        setup(10, "road05", false);
        setup(11, "road06", false);
        setup(12, "road07", false);
        setup(13, "road08", false);
        setup(14, "road09", false);
        setup(15, "road10", false);
        setup(16, "road11", false);
        setup(17, "road12", false);
        setup(18, "table01", false);
        setup(19, "tree_3", true);
        setup(20, "wall", true);
        setup(21, "water00", true);
        setup(22, "water01", true);
        setup(23, "water02", true);
        setup(24, "water03", true);
        setup(25, "water04", true);
        setup(26, "water05", true);
        setup(27, "water06", true);
        setup(28, "water07", true);
        setup(29, "water08", true);
        setup(30, "water09", true);
        setup(31, "water10", true);
        setup(32, "water11", true);
        setup(33, "water12", true);
        setup(34, "water13", true);
        
    }
    public void setup(int index, String imageName, boolean collision){
        UtilityTool uTool = new UtilityTool();
        
        try{
            tile[index] = new Tile();
            tile[index].image = ImageIO.read(getClass().getResourceAsStream("/tiles/" + imageName +".png"));
            tile[index].image = uTool.scaleImage(tile[index].image, gp.tileSize, gp.tileSize);
            tile[index].collision = collision;
            
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    
    //  to render/use the txt files in maps package (mapTileNum[][])
    public void loadMap(String filePath){
        try{
            InputStream is = getClass().getResourceAsStream(filePath); //  "is" is a variable name not the word "is"
            BufferedReader br = new BufferedReader(new InputStreamReader(is)); //  used to reader the contents of the txt file
            
            int col = 0;
            int row = 0;
            
            while(col < gp.maxWorldCol && row < gp.maxWorldRow){
                String line = br.readLine(); //  gets the numbers one by one and puts them
                
                while(col < gp.maxWorldCol){
                    String numbers[] = line.split(" "); //  inside this array
                    
                    int num =  Integer.parseInt(numbers[col]); //  changes the string to integer, kinda like typecasting tho wa ko kasabot ngano ing'ani na style raaahhh
                    mapTileNum[col][row] = num; //  store the extracted num to the inside of mapTileNum
                    col++;
                }
                if(col == gp.maxWorldCol){ //  reset column if max na
                    col = 0;
                    row++;
                }
            }
            br.close();
            
        }catch(Exception e){
            
        }
    }
    
    public void draw(Graphics2D g2){
        
        //  all this shit is used for the bg, like auto rendering the shit
        int col = 0;
        int row = 0;
        
        while(col < gp.maxWorldCol && row < gp.maxWorldRow){
            
            //  start man ta from 0 (beginning column and row) and then extract the number from mapTileNum then store it to tileNum
            int tileNum = mapTileNum[col][row];
            
            //  EXPLANATION FOR THIS PART: #5 14:35
            int worldX = col * gp.tileSize;//  worldCol = 0; worldX = 0 * 48; so x is 0
            int worldY = row * gp.tileSize;//  worldRow = 0; worldY = 0 * 48; so y is 0
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;
            
            
            //  THIS PART IS VERY CRUCIAL !!!!!!!!!!!!!!!!!!!!!!!
            //  crucial ra siya for performance. So if big ass najd ato map, this part here is very useful
            //  Basically, since gamay man ta og screen we don't really need to render/draw/display what's outside
            //  of the screen e.g.(250 or 500 pixels away from the player, those pixels or parts of the map kay di
            //  need irender since di man sad ta makakita, so we only render them if we are near those pixels)
            if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenX && 
               worldX - gp.tileSize < gp.player.worldX + gp.player.screenX && //  the beginning parts sa argument where naay plus tileSize e.g.("worldX + gp.tileSize", etc.) kay para
               worldY + gp.tileSize > gp.player.worldY - gp.player.screenY && //  rana ma render og apil ang 1 tile outside the boundary; without that "+ gp.tileSize" kay once you run
               worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) { //  the code kay you will see black box/line which is the boundary so para wala na siya we add this.
                //  MORE EXPLANATION !!!!!!!!!!!!!!!!!!
                //  so what this if statement does is basically ang edge sa screen like the borders sa screen is the
                //  boundary and we will only draw/render the tile as long as it is WITHIN the boundary
                
                g2.drawImage(tile[tileNum].image, screenX, screenY, null);
            }
            
            
            col++;
            
            //  after first column is done being drawn/rendered
            //  we now draw the next row
            if(col == gp.maxWorldCol){
                col = 0;
                row++;
            }
        }
        
    }
    
    
}
