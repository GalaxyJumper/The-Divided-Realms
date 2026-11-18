package cooking.cookingEvents;

import cooking.CookingSystem;
import java.awt.Graphics2D;
public class AddIngredientEvent extends CookingEvent{
    String ingredientToAdd;
    public AddIngredientEvent(int toolSlot, String ingredient, int time){
        this.toolSlot = toolSlot;
        this.ingredientToAdd = ingredient;
        this.delayBefore = time;
    }

    @Override
    public void update() {
        
    }

    @Override
    public boolean isFinished() {
        String[] ingredients = CookingSystem.getIngredientsInSlot(toolSlot);

        for(String i : ingredients) if(i != null && i.equals(ingredientToAdd)) return true;
        return false;
    }

    @Override
    public double getFinishedQuality() {
        return 1;
    }

    @Override 
    public void drawUI(Graphics2D g){

    }
} 
