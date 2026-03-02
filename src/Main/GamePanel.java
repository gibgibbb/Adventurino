/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Data.SaveLoad;
import Entity.Entity;
import Entity.Player;
import Object.Key;
import Object.OBJ_Trash;
import Object.SuperObject;
import Quest.Objective;
import Quest.Quest;
import Quest.QuestManager;
//import Oject.SuperObject;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
//import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import javax.swing.JPanel;
import tile.TileManager;

/**
 *
 * @author dkent
 */
public class GamePanel extends JPanel implements Runnable{
    
    //SCREEN SETTINGS NI NA PART
    final int originalTileSize = 16; //16x16 pixels ang size sa characs and etc.
    final int scale = 3; // since higher resolution naman ang monitors rn so this is used to make the originalTileSize bigger  
    public final int tileSize = originalTileSize * scale; //48x48 tile size now
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol; // 768 pixels
    public final int screenHeight = tileSize * maxScreenRow; // 576 pixels
    
    //  WORLD SETTINGS
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    
    //FPS for the game
    int FPS = 60;
    
    //SYSTEM
    Graphics2D g2;
    TileManager tileM = new TileManager(this);
    public KeyboardHandler keyH = new KeyboardHandler(this);
    Thread gameThread;
    public CollisionChecker checker = new CollisionChecker(this);
    public AssetSetter aSett = new AssetSetter(this);
    public UI ui = new UI(this);
    public EventHandler eHandler = new EventHandler(this);
    SaveLoad saveLoad = new SaveLoad(this);
    public QuestManager questManager;
    
    public CutSceneManager csManager = new CutSceneManager(this);
    
    //  ENTITY AND OBJECT
    public Player player = new Player(this, keyH);
    public Entity obj[] = new Entity[10]; //  means that we can display 10 objects at the same time. Does't mean we can only create 10 objects in the game
    public Entity npc[]= new Entity[10];
    public Entity monster[] = new Entity[20];
    ArrayList<Entity> entityList = new ArrayList<>();
    
    //  GAME STATE
    public int gameState;
    public final int titleState = 0;
    public final int playState = 1;
    public final int pauseState = 2;
    public final int dialogueState = 3;
    public final int characterState = 4;
    public final int optionsState = 5;
    public final int gameOverState = 6;
    public final int endingState = 7;
    
    //instatiation
    public OBJ_Trash objTrash = new OBJ_Trash(this);
    
    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
        questManager = new QuestManager(this);
        
        setupQuests();
    }
    
    private void setupQuests(){

        Quest sharkQuest = new Quest("Shark's Plea", "Collect 3 pieces of trash for the Shark.");
        sharkQuest.addObjective(new Objective("Collect 3 pcs of trash"));
        questManager.addQuest(sharkQuest);
        
        Quest oldManQuest = new Quest("Old Man's Request", "Slay 3 slime goo for the Old Man.");
        oldManQuest.addObjective(new Objective("Slay 3 slimes"));
        questManager.addQuest(oldManQuest);
        
        Quest lumberManQuest = new Quest("LumberMan's Dilemma", "Slay the Slime King");
        lumberManQuest.addObjective(new Objective("Slay the Slime King"));
        questManager.addQuest(lumberManQuest);
        
    }
    
    public void setupGame(){
        aSett.setObject();
        aSett.setNPC(); 
        aSett.setMonster(); 
        gameState = titleState;
    }
    
    public void retry(){
        player.setDefaultPositions();
        player.restoreLife();
        player.setItems();
        aSett.setNPC(); 
        aSett.setMonster(); 
    }
    
    public void restart(){
        player.setDefaultValues();
        player.setItems();
        aSett.setNPC(); 
        aSett.setMonster(); 
    }
    
    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while(gameThread != null){
            
            double drawInterval = 1000000000/FPS;
            double delta = 0;
            long lastTime = System.nanoTime();
            long currentTime;
            long timer = 0;
            int drawCount = 0;
            
            while(gameThread != null) {
                currentTime = System.nanoTime();
                
                delta += (currentTime - lastTime) / drawInterval;
                timer += (currentTime - lastTime);
                lastTime = currentTime;
                
                if(delta >= 1){
                    update();
                    repaint();
                    delta--;
                    drawCount++;
                }
                
                //  UNCOMMENT TO CHECK FPS
//                if(timer >= 1000000000){
//                    System.out.println("FPS:" + drawCount);
//                    drawCount = 0;
//                    timer = 0;
//                }
            } 
        }
    }
    
    public void update(){ //used for player position and others'
        
        if(gameState == playState) {
            //  PLAYER
            player.update();  //  lets player move
            //NPC
            for (Entity npc1 : npc) {
                if (npc1 != null) {
                    npc1.update();
                }
            }
            for (Entity monster1 : monster) {
                if (monster1 != null) {
                    monster1.update();
                }
            }
    	}
        if(gameState == pauseState) {/* nothing, so freezes everything */}
    }
    
    
    /******************************************
    *  QUEST SYSTEM; FOR NOW I PLACE IT HERE  *
    ******************************************/
    
    public void startQuest(String questTitle) {
        questManager.startQuest(questTitle);
    }
    
    public void incrementTrashCounter() {
        questManager.incrementTrashCounter();
    }

    public void incrementSlimeCounter() {
        questManager.incrementSlimeCounter();
    }
    
    public void slimeKingKilled(){
        questManager.slimeKingKilled();
    }
    
    public void drawQuests(Graphics2D g2) {
        g2.setFont(g2.getFont().deriveFont(15F));
        g2.setColor(Color.white);

        int x = 20;
        int y = 90;
        
        if(gameState == playState){
            
            for (Quest quest : questManager.getQuests()) {
                if (quest.isStarted()) {
                    g2.drawString(quest.getTitle() + ": " + (quest.isCompleted() ? "Completed" : "In Progress"), x, y);
                    y += 30;
                    for (Objective objective : quest.getObjectives()) {
                        g2.drawString("- " + objective.getDescription() + (objective.isCompleted() ? " (Done)" : ""), x + 20, y);
                        y += 20;
                    }
                    y += 20;
                    doneQuest();
                }
            }
        }
    }
    
    public void doneQuest(){
        if(questManager.doneQuest == true){
            player.inventory.add(new Key(this));
            player.hasKey++;
            questManager.doneQuest = false;
        }
    }
    
    public void drawGameOverScreen(Graphics g){
        Graphics2D g2 = (Graphics2D) g;

        g2.setColor(new Color(0, 0, 0, 150));
        g2.fillRect(0, 0, screenWidth, screenHeight);

        g2.setFont(new Font("Arial", Font.BOLD, 50));
        g2.setColor(Color.white);

        int x = (screenWidth - g2.getFontMetrics().stringWidth("Game Over")) / 2;
        int y = screenHeight / 2;

        g2.drawString("Game Over", x, y);
        
    }
    
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        
        //  DEBUGGING
        long drawStart = 0;
        if(keyH.showDebugLine == true){
            drawStart = System.nanoTime();
        }
        
        //  TITLE SCREEN
        if(gameState == titleState){
            ui.draw(g2);
        } else {
            //  IN-GAME PLAYING
            //  TILE
            
            tileM.draw(g2);
            //  OBJECT
            for (Entity object1 : obj) {
                if (object1 != null) {
                    entityList.add(object1);
                }
            }
            
            entityList.add(player);
            
            //  ADD ENTITIES TO THE LIST
            for (Entity npc1 : npc) {
                if (npc1 != null) {
                    entityList.add(npc1);
                }
            }

            for (Entity obj1 : obj) {
                if (obj1 != null) {
                    entityList.add(obj1);
                }
            }

            for (Entity monster1 : monster) {
                if (monster1 != null) {
                    entityList.add(monster1);
                }
            }

            //  SORT
            Collections.sort(entityList, (Entity e1, Entity e2) -> {
                if (e1 == null || e2 == null) {
                    return 0; // or handle this case appropriately
                }
                int result = Integer.compare(e1.worldY, e2.worldY);
                return result;
            });

                //  DRAW ENTITIES
                for(int i = 0; i < entityList.size(); i++) {
                    Entity entity = entityList.get(i);
                    if(entity != null) {
                        entity.draw(g2);
                    }
                }
                //  EMPTY ENTITY LIST
                entityList.clear();
                //  CUTSCENE
                csManager.draw(g2);
            //UI (UI layer will be the most forward)
            ui.draw(g2);
        }
        drawQuests(g2);
        //  PART OF DEBUG
        if(keyH.showDebugLine == true){
            long drawEnd = System.nanoTime();
            long passed = drawEnd - drawStart;
            
            g2.setFont(new Font("Arial", Font.PLAIN,20));
            g2.setColor(Color.white);
            int x = 10;
            int y = 400;
            int lineHeight = 20;
            
            //  PLAYER COORDS
            g2.drawString("X: " + player.worldX, x, y);
            y += lineHeight;
            g2.drawString("Y: " + player.worldY, x, y);
            y += lineHeight;
            g2.drawString("Col: " + (player.worldX + player.hitBox.x)/tileSize, x, y);
            y += lineHeight;
            g2.drawString("Row: " + (player.worldY + player.hitBox.y)/tileSize, x, y);
            y += lineHeight;
            g2.drawString("Render Time: " + passed , x, y);
            System.out.println("Render Time: " + passed);
        } //  RESULT  - 1MIL   = RENDERING TIME
        
        g2.dispose();
    }
}