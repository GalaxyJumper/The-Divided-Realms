package cooking;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;

import org.json.simple.JSONArray;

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

    private boolean isComplete = false;

    public InProgressDish(String dishName){
        JSONArray eventData = (JSONArray)ItemData.getItemProperty(dishName, "eventData");
        for(Object data : eventData){
            cookingEventsQueue.addLast(CookingEvent.fromEventData((String)data));
        }
        this.dishName = dishName;
    }

    public void update(){
        if(cookingEventsQueue.peekFirst() == null || isComplete){
            isComplete = true;
            return;
        }
        long now = System.currentTimeMillis();
        System.out.print("## CURRENT STATE: " + "\n" + 
        "Active? " + (now - lastEventEndTime > cookingEventsQueue.peekFirst().getDelayBefore()) + "\n" +
        "Current event: " + cookingEventsQueue.peekFirst().toString() + "\n" +
        "Wait time: " + (now - lastEventEndTime) + "\n" +
        "Current quality: " + cookingEventsQueue.peekFirst().getFinishedQuality() + "\n");

        if(now - lastEventEndTime < cookingEventsQueue.peekFirst().getDelayBefore()){
            // we're waiting for the next cooking event--don't update.
            return;
        }

        cookingEventsQueue.peekFirst().update();

        // Event completed
        if(cookingEventsQueue.peekFirst().isFinished()){
            CookingEvent frontOfQueue = cookingEventsQueue.removeFirst();

            addNewQualityValue(frontOfQueue.getFinishedQuality());

            lastEventEndTime = now;
            System.out.print(frontOfQueue + " finished with quality " + frontOfQueue.getFinishedQuality() + "\n");

        }

    }

    public String getName(){
        return dishName;
    }

    public double getQuality(){
        if(qualityCount == 0) return 1;
        // else {
        return qualityTotal / qualityCount;
    };

    public void addNewQualityValue(double newValue){
        qualityTotal += newValue;
        qualityCount ++;
    }
    
}
