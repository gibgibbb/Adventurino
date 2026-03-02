/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Monster;

/**
 *
 * @author gibgib
 */
import Entity.Entity;
import Main.GamePanel;
import Main.UtilityTool;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;

/**
 *
 * @author dkent
 */
public class SlimeKing extends Entity {

    GamePanel gp;

    public SlimeKing(GamePanel gp) {
        super(gp);

        this.gp = gp;

        type = 2;
        monType = "slimeKing";
        name = "Dirt Slime";
        speed = 2; // could be 1 for very slow
        maxLife = 5;
        life = maxLife;

        //solidArea is hitbox (clarification/reminder)
        hitBox.x = 3;
        hitBox.y = 18;
        hitBox.width = 42;
        hitBox.height = 30;
        solidAreaDefaultX = hitBox.x;
        solidAreaDefaultY = hitBox.y;

        getImage();
    }

    public void getImage() {

        up1 = setup("/monster/slime_king1", gp.tileSize, gp.tileSize);
        up2 = setup("/monster/slime_king2", gp.tileSize, gp.tileSize);
        up3 = setup("/monster/slime_king3", gp.tileSize, gp.tileSize);
        up4 = setup("/monster/slime_king4", gp.tileSize, gp.tileSize);
        up5 = setup("/monster/slime_king5", gp.tileSize, gp.tileSize);
        up6 = setup("/monster/slime_king6", gp.tileSize, gp.tileSize);
        down1 = setup("/monster/slime_king1", gp.tileSize, gp.tileSize);
        down2 = setup("/monster/slime_king2", gp.tileSize, gp.tileSize);
        down3 = setup("/monster/slime_king3", gp.tileSize, gp.tileSize);
        down4 = setup("/monster/slime_king4", gp.tileSize, gp.tileSize);
        down5 = setup("/monster/slime_king5", gp.tileSize, gp.tileSize);
        down6 = setup("/monster/slime_king6", gp.tileSize, gp.tileSize);
        right1 = setup("/monster/slime_king1", gp.tileSize, gp.tileSize);
        right2 = setup("/monster/slime_king2", gp.tileSize, gp.tileSize);
        right3 = setup("/monster/slime_king3", gp.tileSize, gp.tileSize);
        right4 = setup("/monster/slime_king4", gp.tileSize, gp.tileSize);
        right5 = setup("/monster/slime_king5", gp.tileSize, gp.tileSize);
        right6 = setup("/monster/slime_king6", gp.tileSize, gp.tileSize);
        left1 = setup("/monster/slime_king1", gp.tileSize, gp.tileSize);
        left2 = setup("/monster/slime_king2", gp.tileSize, gp.tileSize);
        left3 = setup("/monster/slime_king3", gp.tileSize, gp.tileSize);
        left4 = setup("/monster/slime_king4", gp.tileSize, gp.tileSize);
        left5 = setup("/monster/slime_king5", gp.tileSize, gp.tileSize);
        left6 = setup("/monster/slime_king6", gp.tileSize, gp.tileSize);

    }

    @Override
    public void draw(Graphics2D g2) {
        drawSlimeKing(g2);
    }

    @Override
    public void setAction() {

        actionLockCounter++;
        if (actionLockCounter == 300) {
            Random random = new Random();
            int i = random.nextInt(50) + 1;

            if (i <= 10) {
                direction = "up";
            }
            if (i > 10 && i <= 25) {
                direction = "left";
            }
            if (i > 25 && i <= 35) {
                direction = "right";
            }
            if (i > 35 && i <= 50) {
                direction = "down";
            }
            actionLockCounter = 0;
        }
    }
}
