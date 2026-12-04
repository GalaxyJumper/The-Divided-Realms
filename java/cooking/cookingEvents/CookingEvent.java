package cooking.cookingEvents;
import java.awt.Graphics2D;

import com.jogamp.opengl.GL2;

public abstract class CookingEvent {

    protected int toolSlot;

    protected int delayBefore;
    
    protected CookingEvent nextEvent;

    public abstract void update();

    public abstract void drawUI(GL2 g);

    public abstract boolean isFinished();

    public abstract double getFinishedQuality();

    public int getDelayBefore(){
        return delayBefore;
    }

    public static CookingEvent fromEventData(String eventData){
        String[] classData = eventData.split(", "); 
        switch(classData[0]){
            case "add":
                return new AddIngredientEvent(
                    Integer.parseInt(classData[1]),
                    classData[2], 
                    Integer.parseInt(classData[3])
                );
            case "timedHit":
                return new TimedHitEvent(
                    Integer.parseInt(classData[1]),
                    Integer.parseInt(classData[2])
                );
            case "stir":
                return new StirEvent(
                    Integer.parseInt(classData[1]),
                    Integer.parseInt(classData[2]),
                    Integer.parseInt(classData[3])
                );
            case "move":
                return new MoveIngredientEvent(
                    Integer.parseInt(classData[1]),
                    Integer.parseInt(classData[2]),
                    Integer.parseInt(classData[3])
                );
            case "tap":
                return new TapEvent(
                    Integer.parseInt(classData[1]),
                    Integer.parseInt(classData[2])
                );
            default:
                return null;
        }
        
    }
    public void setNext(CookingEvent next){
        this.nextEvent = next;
    }
    
    public CookingEvent next(){
        return nextEvent;
    }
    public int getToolSlot(){
        return toolSlot;
    }
    

    @Override 
    public String toString(){
        return this.getClass().getCanonicalName() + " with delayBefore " + this.getDelayBefore() + " and toolSlot " + this.toolSlot;
    }
}       