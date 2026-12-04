package cooking;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;

import org.json.simple.JSONArray;

import com.jogamp.opengl.GL2;

import cooking.cookingEvents.*;
/*

    Data type for keeping track of dishes in progress.

*/
public class InProgressDish {
    private String dishName;

    private long lastEventEndTime = 0;
    

    private double qualityTotal = 0;
    private double qualityCount = 0;
    

    private LinkedList<CookingEvent> cookingEventsQueue = new LinkedList<CookingEvent>();

    private int lastEventToolSlot = -1;
    private boolean isComplete = false;


    public InProgressDish(String dishName){
        JSONArray eventData = (JSONArray)ItemData.getItemProperty(dishName, "eventData");
        for(Object data : eventData){
            cookingEventsQueue.addLast(CookingEvent.fromEventData((String)data));
        }
        lastEventToolSlot = cookingEventsQueue.peekLast().getToolSlot();
        this.dishName = dishName;
    }

    public void update(){
        if(isComplete) return;

        long now = System.currentTimeMillis();
        // System.out.print("## CURRENT STATE: " + "\n" + 
        // "Active? " + (now - lastEventEndTime > cookingEventsQueue.peekFirst().getDelayBefore()) + "\n" +
        // "Current event: " + cookingEventsQueue.peekFirst().toString() + "\n" +
        // "Wait time: " + (now - lastEventEndTime) + "\n" +
        // "Current quality: " + this.getQuality() + "\n");

        // Event completed
        if(cookingEventsQueue.peekFirst().isFinished()){
            CookingEvent frontOfQueue = cookingEventsQueue.removeFirst();


            addNewQualityValue(frontOfQueue.getFinishedQuality());
            //System.out.println("Event completed: " + frontOfQueue.toString() + ", quality: " + frontOfQueue.getFinishedQuality());
            lastEventEndTime = now;

            if(cookingEventsQueue.peekFirst() == null){
                isComplete = true;
                return;
            }

        }

        if(now - lastEventEndTime < cookingEventsQueue.peekFirst().getDelayBefore()){
            // we're waiting for the next cooking event--don't update.
            return;
        }

        cookingEventsQueue.peekFirst().update();


    }
    public void drawUI(GL2 gl2){
        if(cookingEventsQueue.peekFirst() != null){
            cookingEventsQueue.peekFirst().drawUI(gl2);
        }
    }

    public String getName(){
        return dishName;
    }

    public double getQuality(){
        if(qualityCount == 0) return 1;

        return qualityTotal / qualityCount;
    };

    public void addNewQualityValue(double newValue){
        qualityTotal += newValue;
        qualityCount ++;
    }
    public boolean isComplete(){
        return isComplete;
    }
    public int getLastEventToolSlot(){
        return lastEventToolSlot;
    }
    
}
