package cooking.cookingEvents;

import java.awt.Graphics2D;

import com.jogamp.opengl.GL2;

import cooking.CookingSystem;

public class MoveIngredientEvent extends CookingEvent{
    int fromTool;
    int toTool;
    public MoveIngredientEvent(int fromTool, int toTool, int delayBefore){
        this.toolSlot = fromTool;
        this.fromTool = fromTool;
        this.toTool = toTool;
        this.delayBefore = delayBefore;

    }
    @Override
    public void update() {
        // don't really need it lol
    }

    @Override
    public boolean isFinished() {
        return true;//CookingSystem.getIngredientsInSlot(fromTool).length == 0;
    }

    @Override
    public double getFinishedQuality() {
        return 0.5;
    }
    @Override
    public void drawUI(GL2 g) {
        
    }
    
}
