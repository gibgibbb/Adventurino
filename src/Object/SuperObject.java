/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Object;

import Main.GamePanel;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

/**
 *
 * @author gibgib
 */
public class SuperObject {

    public BufferedImage image;
    public String name;
    public boolean collision = false;
    public int worldX, worldY;
    public Rectangle solidArea = new Rectangle(0,0,0,48);
    public int solidAreaDefaultX = 0;
    public int solidAreaDefaultY = 0;

    public void draw(Graphics2D g2, GamePanel gp) {

        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        //  THIS PART IS VERY CRUCIAL !!!!!!!!!!!!!!!!!!!!!!!
        //  crucial ra siya for performance. So if big ass najd ato map, this part here is very useful
        //  Basically, since gamay man ta og screen we don't really need to render/draw/display what's outside
        //  of the screen e.g.(250 or 500 pixels away from the player, those pixels or parts of the map kay di
        //  need irender since di man sad ta makakita, so we only render them if we are near those pixels)
        if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX
                && worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
                && //  the beginning parts sa argument where naay plus tileSize e.g.("worldX + gp.tileSize", etc.) kay para
                worldY + gp.tileSize > gp.player.worldY - gp.player.screenY
                && //  rana ma render og apil ang 1 tile outside the boundary; without that "+ gp.tileSize" kay once you run
                worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) { //  the code kay you will see black box/line which is the boundary so para wala na siya we add this.
            //  MORE EXPLANATION !!!!!!!!!!!!!!!!!!
            //  so what this if statement does is basically ang edge sa screen like the borders sa screen is the
            //  boundary and we will only draw/render the tile as long as it is WITHIN the boundary

            g2.drawImage(image, screenX, screenY, null);
        }
    }

}
