/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quest;

import Main.GamePanel;
import Object.OBJ_Trash;
import Object.Key;
import java.util.ArrayList;

/**
 *
 * @author dkent
 */
public class QuestManager {
    GamePanel gp;
    private ArrayList<Quest> quests;
    private Quest currentQuest;
    public boolean doneQuest;

    public int trashCounter = 0;
    public int slimeCounter = 0;
    public int slimeKing = 0;
    public int hasKey = 0;

    public QuestManager(GamePanel gp) {
        this.gp = gp;
        quests = new ArrayList<>();
        doneQuest = false;
    }

    public void addQuest(Quest quest) {
        quests.add(quest);
    }

    public ArrayList<Quest> getQuests() {
        return quests;
    }

    public void startQuest(String questTitle) {
        for (Quest quest : quests) {
            if (quest.getTitle().equals(questTitle)) {
                currentQuest = quest;
                currentQuest.start();
                break;
            }
        }
    }

    public void checkCompletion() {
        if (currentQuest != null || currentQuest.isCompleted()) {
            rewardPlayer();
            currentQuest = null; // Reset current quest
        }
    }

    public Quest getCurrentQuest() {
        return currentQuest;
    }

    public void rewardPlayer() {
        if (currentQuest.getTitle().equals("Shark's Plea")) {
            // Give player a key for completing Shark's quest
            gp.player.inventory.add(new Key(gp));
            //gp.player.hasKey++;
        }
        if (currentQuest.getTitle().equals("Old Man's Request")) {
            // Give player a key for completing Old Man's quest
            gp.player.inventory.add(new Key(gp));
        }
        if (currentQuest.getTitle().equals("LumberMan's Dilemma")) {
            gp.player.inventory.add(new Key(gp));
        }
    }

    public void incrementTrashCounter() {
        ++trashCounter;
        if (trashCounter >= 3) {
            completeQuest("Shark's Plea");
        }
    }

    public void incrementSlimeCounter() {
        ++slimeCounter;
        if (slimeCounter >= 3) {
            completeQuest("Old Man's Request");
        }
    }
    
    public void slimeKingKilled() {
        ++slimeKing;
        if (slimeKing >= 1) {
            completeQuest("LumberMan's Dilemma");
        }
    }

    private void completeQuest(String questTitle) {
        for (Quest quest : quests) {
            if (quest.getTitle().equals(questTitle)) {
                quest.setCompleted(true);
                doneQuest = true;             
                break;
            }        
        } 
    }
    public int getHasKey(){
        return hasKey;
    }
}