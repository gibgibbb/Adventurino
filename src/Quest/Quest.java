/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quest;

import Main.GamePanel;
import Object.Key;
import java.util.ArrayList;

/**
 *
 * @author dkent
 */
public class Quest {
    GamePanel gp;
    private String title;
    private String description;
    private ArrayList<Objective> objectives;
    private boolean started;
    private boolean completed;
    QuestManager questManager = new QuestManager(gp);

    public Quest(String title, String description) {
        this.title = title;
        this.description = description;
        this.objectives = new ArrayList<>();
        this.started = false;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public ArrayList<Objective> getObjectives() {
        return objectives;
    }

    public void addObjective(Objective objective) {
        objectives.add(objective);
    }

    public boolean isStarted() {
        return started;
    }

    public void start() {
        this.started = true;
    }

    public boolean isCompleted() {
//        if(completed == true){ //  DEBUG PURPOSES
//            System.out.println("Done");
//        }
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void checkCompletion() {
        for (Objective objective : objectives) {
            if (!objective.isCompleted()) {
                completed = false;
                return;
            }
        }
        completed = true;
    }

    @Override
    public String toString() {
        return "Quest{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", objectives=" + objectives +
                ", started=" + started +
                ", completed=" + completed +
                '}';
    }
}